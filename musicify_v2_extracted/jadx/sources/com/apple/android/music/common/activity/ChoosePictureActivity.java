package com.apple.android.music.common.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.apple.android.music.R;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.common.views.PanningZoomView;
import com.apple.android.music.common.views.PanningZoomView.a;
import com.apple.android.music.playback.BR;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ChoosePictureActivity extends BaseActivity {

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final /* synthetic */ int f41188d1 = 0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public Uri f41189S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public PanningZoomView f41190T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public Bitmap f41191U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public View f41192V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public int f41193W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public Loader f41194X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public boolean f41195Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public Uri f41196Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public boolean f41197a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public b f41198b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public final a f41199c1 = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class a extends AsyncTask<Uri, Void, Bitmap> {
        public a() {
        }

        @Override // android.os.AsyncTask
        public final Bitmap doInBackground(Uri[] uriArr) {
            Uri[] uriArr2 = uriArr;
            int i10 = 0;
            File file = new File(uriArr2[0].getPath());
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            ChoosePictureActivity choosePictureActivity = ChoosePictureActivity.this;
            options.inSampleSize = ChoosePictureActivity.Y0(options, choosePictureActivity.f41192V0.getWidth(), choosePictureActivity.f41192V0.getHeight());
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            while (bitmapDecodeFile == null) {
                options.inSampleSize = ChoosePictureActivity.Y0(options, options.outWidth / 2, options.outHeight / 2);
                bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            }
            try {
                int attributeInt = new ExifInterface(new File(uriArr2[0].getPath()).getAbsolutePath()).getAttributeInt("Orientation", 1);
                if (attributeInt == 3) {
                    i10 = BR.horizontalMargin;
                } else if (attributeInt == 6) {
                    i10 = 90;
                } else if (attributeInt == 8) {
                    i10 = BR.likeEnabled;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            if (i10 <= 0) {
                return bitmapDecodeFile;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(i10);
            return Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
        }

        @Override // android.os.AsyncTask
        public final void onCancelled() {
            ChoosePictureActivity.this.f41191U0.recycle();
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            ChoosePictureActivity choosePictureActivity = ChoosePictureActivity.this;
            choosePictureActivity.f41191U0 = bitmap2;
            int i10 = choosePictureActivity.f41193W0 == 0 ? 1 : 2;
            PanningZoomView panningZoomView = choosePictureActivity.f41190T0;
            BitmapDrawable bitmapDrawable = new BitmapDrawable(choosePictureActivity.getResources(), bitmap2);
            panningZoomView.f42429d0 = i10;
            panningZoomView.f42432f = bitmapDrawable.getIntrinsicWidth();
            int intrinsicHeight = bitmapDrawable.getIntrinsicHeight();
            panningZoomView.f42434g = intrinsicHeight;
            panningZoomView.f42424b = bitmapDrawable;
            bitmapDrawable.setBounds(0, 0, panningZoomView.f42432f, intrinsicHeight);
            panningZoomView.l = new ScaleGestureDetector(panningZoomView.f42422a, panningZoomView.new a());
            panningZoomView.requestLayout();
            View view = choosePictureActivity.f41192V0;
            if (view != null) {
                int width = choosePictureActivity.f41193W0 == 0 ? (view.getWidth() * BR.isCollaborative) / BR.isShowOffYourPlaylistMode : view.getWidth();
                int height = choosePictureActivity.f41193W0 == 0 ? (choosePictureActivity.f41192V0.getHeight() * BR.isCollaborative) / BR.isShowOffYourPlaylistMode : choosePictureActivity.f41192V0.getHeight();
                int width2 = bitmap2.getWidth();
                int height2 = bitmap2.getHeight();
                if (width2 < width || height2 < height) {
                    PanningZoomView panningZoomView2 = choosePictureActivity.f41190T0;
                    float x10 = choosePictureActivity.f41192V0.getX();
                    float y10 = choosePictureActivity.f41192V0.getY();
                    panningZoomView2.f42417Q = width;
                    panningZoomView2.f42418T = height;
                    panningZoomView2.f42415L = x10;
                    panningZoomView2.f42416M = y10;
                    panningZoomView2.f42427c0 = true;
                    panningZoomView2.c();
                    panningZoomView2.d();
                    float f10 = panningZoomView2.f42419U;
                    float[] fArr = panningZoomView2.f42431e0;
                    fArr[2] = f10;
                    fArr[5] = panningZoomView2.f42421W;
                    float f11 = panningZoomView2.f42448x;
                    fArr[0] = f11;
                    fArr[4] = f11;
                    panningZoomView2.f42433f0.setValues(fArr);
                    panningZoomView2.invalidate();
                } else {
                    PanningZoomView panningZoomView3 = choosePictureActivity.f41190T0;
                    float x11 = choosePictureActivity.f41192V0.getX();
                    float y11 = choosePictureActivity.f41192V0.getY();
                    panningZoomView3.f42417Q = width;
                    panningZoomView3.f42418T = height;
                    panningZoomView3.f42415L = x11;
                    panningZoomView3.f42416M = y11;
                    panningZoomView3.requestLayout();
                }
            }
            choosePictureActivity.f41197a1 = true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends AsyncTask<Void, Void, File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ChoosePictureActivity f41201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Rect f41202b;

        public final File a(Bitmap bitmap) {
            ChoosePictureActivity choosePictureActivity = this.f41201a;
            File file = new File(choosePictureActivity.getExternalCacheDir() != null ? choosePictureActivity.getExternalCacheDir() : choosePictureActivity.getCacheDir(), "photo_upload" + new Date().getTime() + ".png");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                return file;
            } catch (FileNotFoundException e10) {
                e10.printStackTrace();
                return file;
            } catch (IOException e11) {
                e11.printStackTrace();
                return file;
            }
        }

        @Override // android.os.AsyncTask
        public final File doInBackground(Void[] voidArr) {
            ChoosePictureActivity choosePictureActivity = this.f41201a;
            Bitmap bitmap = choosePictureActivity.f41191U0;
            Rect rect = this.f41202b;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), rect.height(), (Matrix) null, false);
            float dimension = choosePictureActivity.getResources().getDimension(R.dimen.photo_crop_max_dimension_upload);
            int width = bitmapCreateBitmap.getWidth();
            int height = bitmapCreateBitmap.getHeight();
            float f10 = width;
            if (f10 <= dimension && height <= dimension) {
                File fileA = a(bitmapCreateBitmap);
                bitmapCreateBitmap.recycle();
                return fileA;
            }
            float f11 = width > height ? dimension / f10 : dimension / height;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, (int) (f10 * f11), (int) (height * f11), false);
            File fileA2 = a(bitmapCreateScaledBitmap);
            bitmapCreateBitmap.recycle();
            bitmapCreateScaledBitmap.recycle();
            return fileA2;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(File file) {
            File file2 = file;
            if (isCancelled()) {
                return;
            }
            ChoosePictureActivity choosePictureActivity = this.f41201a;
            int i10 = ChoosePictureActivity.f41188d1;
            choosePictureActivity.getClass();
            choosePictureActivity.f41196Z0 = Uri.fromFile(file2);
            choosePictureActivity.f41195Y0 = false;
            Intent intent = new Intent();
            intent.setType("image/*");
            intent.putExtra("imageUri", choosePictureActivity.f41196Z0.toString());
            choosePictureActivity.setResult(-1, intent);
            choosePictureActivity.f41191U0.recycle();
            choosePictureActivity.finish();
        }
    }

    public static int Y0(BitmapFactory.Options options, int i10, int i11) {
        int i12 = options.outHeight;
        int i13 = options.outWidth;
        int i14 = 1;
        if (i12 <= i11 && i13 <= i10) {
            return 1;
        }
        int i15 = i12 / 2;
        int i16 = i13 / 2;
        while (i15 / i14 > i11 && i16 / i14 > i10) {
            i14 *= 2;
        }
        return i14;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.fragment_choose_picture);
        if (bundle == null) {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                finish();
                return;
            } else {
                this.f41193W0 = extras.getInt("Mode", 1);
                this.f41195Y0 = extras.getBoolean("save", true);
                this.f41189S0 = Uri.parse(extras.getString("Image"));
            }
        } else {
            this.f41193W0 = bundle.getInt("Mode", 1);
            this.f41195Y0 = bundle.getBoolean("save", true);
            this.f41189S0 = Uri.parse(bundle.getString("Image"));
        }
        this.f41194X0 = (Loader) findViewById(R.id.fuse_progress_indicator);
        this.f41190T0 = (PanningZoomView) findViewById(R.id.choosepicture_zoom);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_actionbar);
        p212k.h hVar = (p212k.h) O();
        Object obj = hVar.f61600k;
        if (obj instanceof Activity) {
            hVar.G();
            p212k.a aVar = hVar.f61580L;
            if (aVar instanceof p212k.y) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            hVar.f61581M = null;
            if (aVar != null) {
                aVar.h();
            }
            hVar.f61580L = null;
            if (toolbar != null) {
                p212k.v vVar = new p212k.v(toolbar, obj != null ? ((Activity) obj).getTitle() : hVar.f61582Q, hVar.f61616y);
                hVar.f61580L = vVar;
                hVar.f61616y.f61625b = vVar.f61675c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                hVar.f61616y.f61625b = null;
            }
            hVar.h();
        }
        P().m(true);
        Intent intent = getIntent();
        if (intent == null || !intent.hasExtra("titleOfPage")) {
            getString(R.string.edit_user_profile_actionbartitle);
        } else {
            intent.getStringExtra("titleOfPage");
        }
        int i10 = this.f41193W0;
        if (i10 == 0) {
            View viewFindViewById = findViewById(R.id.choosepicture_circle);
            this.f41192V0 = viewFindViewById;
            viewFindViewById.setVisibility(0);
        } else if (i10 != 2) {
            View viewFindViewById2 = findViewById(R.id.choosepicture_box);
            this.f41192V0 = viewFindViewById2;
            viewFindViewById2.setVisibility(0);
        } else {
            View viewFindViewById3 = findViewById(R.id.choose_picture_square_box);
            this.f41192V0 = viewFindViewById3;
            viewFindViewById3.setVisibility(0);
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (this.f41198b1 != null) {
            this.f41199c1.cancel(true);
            this.f41198b1.cancel(true);
            this.f41198b1.f41201a = null;
            this.f41198b1 = null;
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.menu_item_userprofile_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.f41198b1 == null && this.f41197a1) {
            this.f41190T0.a(true);
            this.f41194X0.e(true);
            Rect rect = new Rect();
            this.f41190T0.b(rect);
            this.f41190T0.setEnabled(false);
            b bVar = new b();
            bVar.f41201a = this;
            bVar.f41202b = rect;
            this.f41198b1 = bVar;
            bVar.execute(new Void[0]);
        }
        return true;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f41192V0.post(new A(this));
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("Mode", this.f41193W0);
        bundle.putBoolean("save", this.f41195Y0);
        bundle.putString("Image", this.f41189S0.toString());
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final int w0() {
        return R.menu.activity_userprofile_edit;
    }
}
