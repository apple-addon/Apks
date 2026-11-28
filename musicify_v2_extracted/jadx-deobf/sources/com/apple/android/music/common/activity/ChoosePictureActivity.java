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
import com.apple.android.music.common.views.PanningZoomView.C12100a;
import com.apple.android.music.playback.C13449BR;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;
import p722k.AbstractC19606a;
import p722k.C19627v;
import p722k.C19630y;
import p722k.LayoutInflaterFactory2C19613h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ChoosePictureActivity extends BaseActivity {

    /* JADX INFO: renamed from: d1 */
    public static final /* synthetic */ int f42380d1 = 0;

    /* JADX INFO: renamed from: S0 */
    public Uri f42381S0;

    /* JADX INFO: renamed from: T0 */
    public PanningZoomView f42382T0;

    /* JADX INFO: renamed from: U0 */
    public Bitmap f42383U0;

    /* JADX INFO: renamed from: V0 */
    public View f42384V0;

    /* JADX INFO: renamed from: W0 */
    public int f42385W0;

    /* JADX INFO: renamed from: X0 */
    public Loader f42386X0;

    /* JADX INFO: renamed from: Y0 */
    public boolean f42387Y0;

    /* JADX INFO: renamed from: Z0 */
    public Uri f42388Z0;

    /* JADX INFO: renamed from: a1 */
    public boolean f42389a1;

    /* JADX INFO: renamed from: b1 */
    public AsyncTaskC11756b f42390b1;

    /* JADX INFO: renamed from: c1 */
    public final AsyncTaskC11755a f42391c1 = new AsyncTaskC11755a();

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.ChoosePictureActivity$a */
    /* JADX INFO: compiled from: MusicApp */
    public class AsyncTaskC11755a extends AsyncTask<Uri, Void, Bitmap> {
        public AsyncTaskC11755a() {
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
            options.inSampleSize = ChoosePictureActivity.m15982Y0(options, choosePictureActivity.f42384V0.getWidth(), choosePictureActivity.f42384V0.getHeight());
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            while (bitmapDecodeFile == null) {
                options.inSampleSize = ChoosePictureActivity.m15982Y0(options, options.outWidth / 2, options.outHeight / 2);
                bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            }
            try {
                int attributeInt = new ExifInterface(new File(uriArr2[0].getPath()).getAbsolutePath()).getAttributeInt("Orientation", 1);
                if (attributeInt == 3) {
                    i10 = C13449BR.horizontalMargin;
                } else if (attributeInt == 6) {
                    i10 = 90;
                } else if (attributeInt == 8) {
                    i10 = C13449BR.likeEnabled;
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
            ChoosePictureActivity.this.f42383U0.recycle();
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            ChoosePictureActivity choosePictureActivity = ChoosePictureActivity.this;
            choosePictureActivity.f42383U0 = bitmap2;
            int i10 = choosePictureActivity.f42385W0 == 0 ? 1 : 2;
            PanningZoomView panningZoomView = choosePictureActivity.f42382T0;
            BitmapDrawable bitmapDrawable = new BitmapDrawable(choosePictureActivity.getResources(), bitmap2);
            panningZoomView.f43629d0 = i10;
            panningZoomView.f43632f = bitmapDrawable.getIntrinsicWidth();
            int intrinsicHeight = bitmapDrawable.getIntrinsicHeight();
            panningZoomView.f43634g = intrinsicHeight;
            panningZoomView.f43624b = bitmapDrawable;
            bitmapDrawable.setBounds(0, 0, panningZoomView.f43632f, intrinsicHeight);
            panningZoomView.f43643l = new ScaleGestureDetector(panningZoomView.f43622a, panningZoomView.new C12100a());
            panningZoomView.requestLayout();
            View view = choosePictureActivity.f42384V0;
            if (view != null) {
                int width = choosePictureActivity.f42385W0 == 0 ? (view.getWidth() * C13449BR.isCollaborative) / C13449BR.isShowOffYourPlaylistMode : view.getWidth();
                int height = choosePictureActivity.f42385W0 == 0 ? (choosePictureActivity.f42384V0.getHeight() * C13449BR.isCollaborative) / C13449BR.isShowOffYourPlaylistMode : choosePictureActivity.f42384V0.getHeight();
                int width2 = bitmap2.getWidth();
                int height2 = bitmap2.getHeight();
                if (width2 < width || height2 < height) {
                    PanningZoomView panningZoomView2 = choosePictureActivity.f42382T0;
                    float x10 = choosePictureActivity.f42384V0.getX();
                    float y10 = choosePictureActivity.f42384V0.getY();
                    panningZoomView2.f43617Q = width;
                    panningZoomView2.f43618T = height;
                    panningZoomView2.f43615L = x10;
                    panningZoomView2.f43616M = y10;
                    panningZoomView2.f43627c0 = true;
                    panningZoomView2.m16170c();
                    panningZoomView2.m16171d();
                    float f10 = panningZoomView2.f43619U;
                    float[] fArr = panningZoomView2.f43631e0;
                    fArr[2] = f10;
                    fArr[5] = panningZoomView2.f43621W;
                    float f11 = panningZoomView2.f43649x;
                    fArr[0] = f11;
                    fArr[4] = f11;
                    panningZoomView2.f43633f0.setValues(fArr);
                    panningZoomView2.invalidate();
                } else {
                    PanningZoomView panningZoomView3 = choosePictureActivity.f42382T0;
                    float x11 = choosePictureActivity.f42384V0.getX();
                    float y11 = choosePictureActivity.f42384V0.getY();
                    panningZoomView3.f43617Q = width;
                    panningZoomView3.f43618T = height;
                    panningZoomView3.f43615L = x11;
                    panningZoomView3.f43616M = y11;
                    panningZoomView3.requestLayout();
                }
            }
            choosePictureActivity.f42389a1 = true;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.ChoosePictureActivity$b */
    /* JADX INFO: compiled from: MusicApp */
    public class AsyncTaskC11756b extends AsyncTask<Void, Void, File> {

        /* JADX INFO: renamed from: a */
        public ChoosePictureActivity f42393a;

        /* JADX INFO: renamed from: b */
        public Rect f42394b;

        /* JADX INFO: renamed from: a */
        public final File m15983a(Bitmap bitmap) {
            ChoosePictureActivity choosePictureActivity = this.f42393a;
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
            ChoosePictureActivity choosePictureActivity = this.f42393a;
            Bitmap bitmap = choosePictureActivity.f42383U0;
            Rect rect = this.f42394b;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), rect.height(), (Matrix) null, false);
            float dimension = choosePictureActivity.getResources().getDimension(R.dimen.photo_crop_max_dimension_upload);
            int width = bitmapCreateBitmap.getWidth();
            int height = bitmapCreateBitmap.getHeight();
            float f10 = width;
            if (f10 <= dimension && height <= dimension) {
                File fileM15983a = m15983a(bitmapCreateBitmap);
                bitmapCreateBitmap.recycle();
                return fileM15983a;
            }
            float f11 = width > height ? dimension / f10 : dimension / height;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, (int) (f10 * f11), (int) (height * f11), false);
            File fileM15983a2 = m15983a(bitmapCreateScaledBitmap);
            bitmapCreateBitmap.recycle();
            bitmapCreateScaledBitmap.recycle();
            return fileM15983a2;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(File file) {
            File file2 = file;
            if (isCancelled()) {
                return;
            }
            ChoosePictureActivity choosePictureActivity = this.f42393a;
            int i10 = ChoosePictureActivity.f42380d1;
            choosePictureActivity.getClass();
            choosePictureActivity.f42388Z0 = Uri.fromFile(file2);
            choosePictureActivity.f42387Y0 = false;
            Intent intent = new Intent();
            intent.setType("image/*");
            intent.putExtra("imageUri", choosePictureActivity.f42388Z0.toString());
            choosePictureActivity.setResult(-1, intent);
            choosePictureActivity.f42383U0.recycle();
            choosePictureActivity.finish();
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public static int m15982Y0(BitmapFactory.Options options, int i10, int i11) {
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

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.ActivityC11278p, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.fragment_choose_picture);
        if (bundle == null) {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                finish();
                return;
            } else {
                this.f42385W0 = extras.getInt("Mode", 1);
                this.f42387Y0 = extras.getBoolean("save", true);
                this.f42381S0 = Uri.parse(extras.getString("Image"));
            }
        } else {
            this.f42385W0 = bundle.getInt("Mode", 1);
            this.f42387Y0 = bundle.getBoolean("save", true);
            this.f42381S0 = Uri.parse(bundle.getString("Image"));
        }
        this.f42386X0 = (Loader) findViewById(R.id.fuse_progress_indicator);
        this.f42382T0 = (PanningZoomView) findViewById(R.id.choosepicture_zoom);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar_actionbar);
        LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = (LayoutInflaterFactory2C19613h) m26101O();
        Object obj = layoutInflaterFactory2C19613h.f63198k;
        if (obj instanceof Activity) {
            layoutInflaterFactory2C19613h.m26133G();
            AbstractC19606a abstractC19606a = layoutInflaterFactory2C19613h.f63178L;
            if (abstractC19606a instanceof C19630y) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            layoutInflaterFactory2C19613h.f63179M = null;
            if (abstractC19606a != null) {
                abstractC19606a.mo26078h();
            }
            layoutInflaterFactory2C19613h.f63178L = null;
            if (toolbar != null) {
                C19627v c19627v = new C19627v(toolbar, obj != null ? ((Activity) obj).getTitle() : layoutInflaterFactory2C19613h.f63180Q, layoutInflaterFactory2C19613h.f63215y);
                layoutInflaterFactory2C19613h.f63178L = c19627v;
                layoutInflaterFactory2C19613h.f63215y.f63224b = c19627v.f63275c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                layoutInflaterFactory2C19613h.f63215y.f63224b = null;
            }
            layoutInflaterFactory2C19613h.mo26111h();
        }
        m26102P().mo26083m(true);
        Intent intent = getIntent();
        if (intent == null || !intent.hasExtra("titleOfPage")) {
            getString(R.string.edit_user_profile_actionbartitle);
        } else {
            intent.getStringExtra("titleOfPage");
        }
        int i10 = this.f42385W0;
        if (i10 == 0) {
            View viewFindViewById = findViewById(R.id.choosepicture_circle);
            this.f42384V0 = viewFindViewById;
            viewFindViewById.setVisibility(0);
        } else if (i10 != 2) {
            View viewFindViewById2 = findViewById(R.id.choosepicture_box);
            this.f42384V0 = viewFindViewById2;
            viewFindViewById2.setVisibility(0);
        } else {
            View viewFindViewById3 = findViewById(R.id.choose_picture_square_box);
            this.f42384V0 = viewFindViewById3;
            viewFindViewById3.setVisibility(0);
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (this.f42390b1 != null) {
            this.f42391c1.cancel(true);
            this.f42390b1.cancel(true);
            this.f42390b1.f42393a = null;
            this.f42390b1 = null;
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.menu_item_userprofile_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (this.f42390b1 == null && this.f42389a1) {
            this.f42382T0.m16168a(true);
            this.f42386X0.m16163e(true);
            Rect rect = new Rect();
            this.f42382T0.m16169b(rect);
            this.f42382T0.setEnabled(false);
            AsyncTaskC11756b asyncTaskC11756b = new AsyncTaskC11756b();
            asyncTaskC11756b.f42393a = this;
            asyncTaskC11756b.f42394b = rect;
            this.f42390b1 = asyncTaskC11756b;
            asyncTaskC11756b.execute(new Void[0]);
        }
        return true;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f42384V0.post(new RunnableC11729A(this));
    }

    @Override // p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("Mode", this.f42385W0);
        bundle.putBoolean("save", this.f42387Y0);
        bundle.putString("Image", this.f42381S0.toString());
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: w0 */
    public final int mo15979w0() {
        return R.menu.activity_userprofile_edit;
    }
}
