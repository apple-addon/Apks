package androidx.mediarouter.app;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import android.view.animation.TranslateAnimation;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.apple.android.music.R;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.C;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public static final int f32195R0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public Uri f32196A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public boolean f32197B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public Bitmap f32198C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public int f32199D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public boolean f32200E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public boolean f32201F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public boolean f32202G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Button f32203H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public boolean f32204H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public boolean f32205I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public int f32206J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public int f32207K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Button f32208L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public int f32209L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public ImageButton f32210M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public Interpolator f32211M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public final Interpolator f32212N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final Interpolator f32213O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public final AccessibilityManager f32214P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public MediaRouteExpandCollapseButton f32215Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public final a f32216Q0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public FrameLayout f32217T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public LinearLayout f32218U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public FrameLayout f32219V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public ImageView f32220W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public TextView f32221X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public TextView f32222Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public TextView f32223Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final boolean f32224a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final boolean f32225b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public LinearLayout f32226c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public RelativeLayout f32227d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public LinearLayout f32228e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public View f32229f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final N4.m f32230g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public OverlayListView f32231g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f32232h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public m f32233h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ArrayList f32234i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final N4.m.g f32235j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public HashSet f32236j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f32237k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public HashSet f32238k0;
    public boolean l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public HashSet f32239l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public SeekBar f32240m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public l f32241n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public N4.m.g f32242o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f32243p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f32244q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f32245r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final int f32246s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public HashMap f32247t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public MediaControllerCompat f32248u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final j f32249v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public PlaybackStateCompat f32250w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f32251x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public MediaDescriptionCompat f32252x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f32253y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public AsyncTaskC0380i f32254y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public Bitmap f32255z0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            i iVar = i.this;
            iVar.i(true);
            iVar.f32231g0.requestLayout();
            iVar.f32231g0.getViewTreeObserver().addOnGlobalLayoutListener(new androidx.mediarouter.app.g(iVar));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            i.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PendingIntent sessionActivity;
            i iVar = i.this;
            MediaControllerCompat mediaControllerCompat = iVar.f32248u0;
            if (mediaControllerCompat == null || (sessionActivity = mediaControllerCompat.f29205a.f29207a.getSessionActivity()) == null) {
                return;
            }
            try {
                sessionActivity.send();
                iVar.dismiss();
            } catch (PendingIntent.CanceledException unused) {
                sessionActivity.toString();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            i iVar = i.this;
            boolean z10 = iVar.f32202G0;
            iVar.f32202G0 = !z10;
            if (!z10) {
                iVar.f32231g0.setVisibility(0);
            }
            iVar.f32211M0 = iVar.f32202G0 ? iVar.f32212N0 : iVar.f32213O0;
            iVar.t(true);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f32260a;

        public f(boolean z10) {
            this.f32260a = z10;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            int iK;
            HashMap map;
            HashMap map2;
            Bitmap bitmap;
            i iVar = i.this;
            iVar.f32219V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            if (iVar.f32204H0) {
                iVar.f32205I0 = true;
                return;
            }
            int i10 = iVar.f32226c0.getLayoutParams().height;
            i.n(iVar.f32226c0, -1);
            iVar.u(iVar.h());
            View decorView = iVar.getWindow().getDecorView();
            decorView.measure(View.MeasureSpec.makeMeasureSpec(iVar.getWindow().getAttributes().width, C.BUFFER_FLAG_ENCRYPTED), 0);
            i.n(iVar.f32226c0, i10);
            if (!(iVar.f32220W.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) iVar.f32220W.getDrawable()).getBitmap()) == null) {
                iK = 0;
            } else {
                iK = iVar.k(bitmap.getWidth(), bitmap.getHeight());
                iVar.f32220W.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
            }
            int iL = iVar.l(iVar.h());
            int size = iVar.f32234i0.size();
            boolean zM = iVar.m();
            N4.m.g gVar = iVar.f32235j;
            int size2 = zM ? Collections.unmodifiableList(gVar.f12871v).size() * iVar.f32244q0 : 0;
            if (size > 0) {
                size2 += iVar.f32246s0;
            }
            int iMin = Math.min(size2, iVar.f32245r0);
            if (!iVar.f32202G0) {
                iMin = 0;
            }
            int iMax = Math.max(iK, iMin) + iL;
            Rect rect = new Rect();
            decorView.getWindowVisibleDisplayFrame(rect);
            int iHeight = rect.height() - (iVar.f32218U.getMeasuredHeight() - iVar.f32219V.getMeasuredHeight());
            if (iK <= 0 || iMax > iHeight) {
                if (iVar.f32226c0.getMeasuredHeight() + iVar.f32231g0.getLayoutParams().height >= iVar.f32219V.getMeasuredHeight()) {
                    iVar.f32220W.setVisibility(8);
                }
                iMax = iMin + iL;
                iK = 0;
            } else {
                iVar.f32220W.setVisibility(0);
                i.n(iVar.f32220W, iK);
            }
            if (!iVar.h() || iMax > iHeight) {
                iVar.f32227d0.setVisibility(8);
            } else {
                iVar.f32227d0.setVisibility(0);
            }
            iVar.u(iVar.f32227d0.getVisibility() == 0);
            int iL2 = iVar.l(iVar.f32227d0.getVisibility() == 0);
            int iMax2 = Math.max(iK, iMin) + iL2;
            if (iMax2 > iHeight) {
                iMin -= iMax2 - iHeight;
            } else {
                iHeight = iMax2;
            }
            iVar.f32226c0.clearAnimation();
            iVar.f32231g0.clearAnimation();
            iVar.f32219V.clearAnimation();
            boolean z10 = this.f32260a;
            if (z10) {
                iVar.f(iVar.f32226c0, iL2);
                iVar.f(iVar.f32231g0, iMin);
                iVar.f(iVar.f32219V, iHeight);
            } else {
                i.n(iVar.f32226c0, iL2);
                i.n(iVar.f32231g0, iMin);
                i.n(iVar.f32219V, iHeight);
            }
            i.n(iVar.f32217T, rect.height());
            List listUnmodifiableList = Collections.unmodifiableList(gVar.f12871v);
            if (listUnmodifiableList.isEmpty()) {
                iVar.f32234i0.clear();
                iVar.f32233h0.notifyDataSetChanged();
                return;
            }
            if (new HashSet(iVar.f32234i0).equals(new HashSet(listUnmodifiableList))) {
                iVar.f32233h0.notifyDataSetChanged();
                return;
            }
            if (z10) {
                OverlayListView overlayListView = iVar.f32231g0;
                m mVar = iVar.f32233h0;
                map = new HashMap();
                int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
                for (int i11 = 0; i11 < overlayListView.getChildCount(); i11++) {
                    N4.m.g item = mVar.getItem(firstVisiblePosition + i11);
                    View childAt = overlayListView.getChildAt(i11);
                    map.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
                }
            } else {
                map = null;
            }
            if (z10) {
                OverlayListView overlayListView2 = iVar.f32231g0;
                m mVar2 = iVar.f32233h0;
                map2 = new HashMap();
                int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
                for (int i12 = 0; i12 < overlayListView2.getChildCount(); i12++) {
                    N4.m.g item2 = mVar2.getItem(firstVisiblePosition2 + i12);
                    View childAt2 = overlayListView2.getChildAt(i12);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                    childAt2.draw(new Canvas(bitmapCreateBitmap));
                    map2.put(item2, new BitmapDrawable(iVar.f32237k.getResources(), bitmapCreateBitmap));
                }
            } else {
                map2 = null;
            }
            ArrayList arrayList = iVar.f32234i0;
            HashSet hashSet = new HashSet(listUnmodifiableList);
            hashSet.removeAll(arrayList);
            iVar.f32236j0 = hashSet;
            HashSet hashSet2 = new HashSet(iVar.f32234i0);
            hashSet2.removeAll(listUnmodifiableList);
            iVar.f32238k0 = hashSet2;
            iVar.f32234i0.addAll(0, iVar.f32236j0);
            iVar.f32234i0.removeAll(iVar.f32238k0);
            iVar.f32233h0.notifyDataSetChanged();
            if (z10 && iVar.f32202G0) {
                if (iVar.f32238k0.size() + iVar.f32236j0.size() > 0) {
                    iVar.f32231g0.setEnabled(false);
                    iVar.f32231g0.requestLayout();
                    iVar.f32204H0 = true;
                    iVar.f32231g0.getViewTreeObserver().addOnGlobalLayoutListener(new androidx.mediarouter.app.j(iVar, map, map2));
                    return;
                }
            }
            iVar.f32236j0 = null;
            iVar.f32238k0 = null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g extends Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f32262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f32263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f32264c;

        public g(View view, int i10, int i11) {
            this.f32262a = i10;
            this.f32263b = i11;
            this.f32264c = view;
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f10, Transformation transformation) {
            int i10 = this.f32263b;
            int i11 = this.f32262a;
            i.n(this.f32264c, i11 - ((int) ((i11 - i10) * f10)));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int i10;
            PlaybackStateCompat playbackStateCompat;
            int id2 = view.getId();
            i iVar = i.this;
            if (id2 == 16908313 || id2 == 16908314) {
                if (iVar.f32235j.g()) {
                    i10 = id2 == 16908313 ? 2 : 1;
                    iVar.f32230g.getClass();
                    N4.m.m(i10);
                }
                iVar.dismiss();
                return;
            }
            if (id2 != R.id.mr_control_playback_ctrl) {
                if (id2 == R.id.mr_close) {
                    iVar.dismiss();
                    return;
                }
                return;
            }
            MediaControllerCompat mediaControllerCompat = iVar.f32248u0;
            if (mediaControllerCompat == null || (playbackStateCompat = iVar.f32250w0) == null) {
                return;
            }
            int i11 = 0;
            i10 = playbackStateCompat.f29251a != 3 ? 0 : 1;
            if (i10 != 0 && (playbackStateCompat.f29255e & 514) != 0) {
                mediaControllerCompat.f29205a.f29207a.getTransportControls().pause();
                i11 = R.string.mr_controller_pause;
            } else if (i10 != 0 && (playbackStateCompat.f29255e & 1) != 0) {
                mediaControllerCompat.f29205a.f29207a.getTransportControls().stop();
                i11 = R.string.mr_controller_stop;
            } else if (i10 == 0 && (playbackStateCompat.f29255e & 516) != 0) {
                mediaControllerCompat.f29205a.f29207a.getTransportControls().play();
                i11 = R.string.mr_controller_play;
            }
            AccessibilityManager accessibilityManager = iVar.f32214P0;
            if (accessibilityManager == null || !accessibilityManager.isEnabled() || i11 == 0) {
                return;
            }
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(C.ROLE_FLAG_HAS_CHAPTER_TRACK);
            accessibilityEventObtain.setPackageName(iVar.f32237k.getPackageName());
            accessibilityEventObtain.setClassName(h.class.getName());
            accessibilityEventObtain.getText().add(iVar.f32237k.getString(i11));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.i$i, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class AsyncTaskC0380i extends AsyncTask<Void, Void, Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bitmap f32266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uri f32267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32268c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f32269d;

        public AsyncTaskC0380i() {
            MediaDescriptionCompat mediaDescriptionCompat = i.this.f32252x0;
            Bitmap bitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f29190e;
            if (bitmap != null && bitmap.isRecycled()) {
                bitmap = null;
            }
            this.f32266a = bitmap;
            MediaDescriptionCompat mediaDescriptionCompat2 = i.this.f32252x0;
            this.f32267b = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.f29191f : null;
        }

        public final BufferedInputStream a(Uri uri) throws IOException {
            InputStream inputStreamOpenInputStream;
            String lowerCase = uri.getScheme().toLowerCase();
            if ("android.resource".equals(lowerCase) || GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equals(lowerCase) || "file".equals(lowerCase)) {
                inputStreamOpenInputStream = i.this.f32237k.getContentResolver().openInputStream(uri);
            } else {
                URLConnection uRLConnectionOpenConnection = new URL(uri.toString()).openConnection();
                int i10 = i.f32195R0;
                uRLConnectionOpenConnection.setConnectTimeout(i10);
                uRLConnectionOpenConnection.setReadTimeout(i10);
                inputStreamOpenInputStream = uRLConnectionOpenConnection.getInputStream();
            }
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            return new BufferedInputStream(inputStreamOpenInputStream);
        }

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x001f: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:32), block:B:14:0x001f */
        @Override // android.os.AsyncTask
        public final Bitmap doInBackground(Void[] voidArr) throws Throwable {
            InputStream inputStream;
            BufferedInputStream bufferedInputStreamA;
            InputStream inputStream2 = null;
            Bitmap bitmapDecodeStream = this.f32266a;
            if (bitmapDecodeStream == null) {
                Uri uri = this.f32267b;
                try {
                    if (uri != null) {
                        try {
                            bufferedInputStreamA = a(uri);
                            try {
                                try {
                                    if (bufferedInputStreamA == null) {
                                        Objects.toString(uri);
                                        if (bufferedInputStreamA == null) {
                                            return null;
                                        }
                                    } else {
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inJustDecodeBounds = true;
                                        BitmapFactory.decodeStream(bufferedInputStreamA, null, options);
                                        if (options.outWidth != 0 && options.outHeight != 0) {
                                            try {
                                                bufferedInputStreamA.reset();
                                            } catch (IOException unused) {
                                                bufferedInputStreamA.close();
                                                bufferedInputStreamA = a(uri);
                                                if (bufferedInputStreamA == null) {
                                                    Objects.toString(uri);
                                                    if (bufferedInputStreamA == null) {
                                                        return null;
                                                    }
                                                }
                                                bufferedInputStreamA.close();
                                                return null;
                                            }
                                            options.inJustDecodeBounds = false;
                                            options.inSampleSize = Math.max(1, Integer.highestOneBit(options.outHeight / i.this.k(options.outWidth, options.outHeight)));
                                            if (isCancelled()) {
                                                bufferedInputStreamA.close();
                                                return null;
                                            }
                                            bitmapDecodeStream = BitmapFactory.decodeStream(bufferedInputStreamA, null, options);
                                            try {
                                                bufferedInputStreamA.close();
                                            } catch (IOException unused2) {
                                            }
                                        }
                                    }
                                    bufferedInputStreamA.close();
                                    return null;
                                } catch (IOException unused3) {
                                    return null;
                                }
                            } catch (IOException unused4) {
                                Objects.toString(uri);
                                if (bufferedInputStreamA != null) {
                                    try {
                                        bufferedInputStreamA.close();
                                    } catch (IOException unused5) {
                                    }
                                }
                                bitmapDecodeStream = null;
                            }
                        } catch (IOException unused6) {
                            bufferedInputStreamA = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (IOException unused7) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        bitmapDecodeStream = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    inputStream2 = inputStream;
                }
            }
            if (bitmapDecodeStream != null && bitmapDecodeStream.isRecycled()) {
                Objects.toString(bitmapDecodeStream);
                return null;
            }
            if (bitmapDecodeStream != null && bitmapDecodeStream.getWidth() < bitmapDecodeStream.getHeight()) {
                V4.b.C0244b c0244b = new V4.b.C0244b(bitmapDecodeStream);
                c0244b.f23477c = 1;
                ArrayList arrayList = c0244b.a().f23471a;
                this.f32268c = Collections.unmodifiableList(arrayList).isEmpty() ? 0 : ((V4.b.d) Collections.unmodifiableList(arrayList).get(0)).f23484d;
            }
            return bitmapDecodeStream;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            i iVar = i.this;
            iVar.f32254y0 = null;
            Bitmap bitmap3 = iVar.f32255z0;
            Bitmap bitmap4 = this.f32266a;
            boolean zEquals = Objects.equals(bitmap3, bitmap4);
            Uri uri = this.f32267b;
            if (zEquals && Objects.equals(iVar.f32196A0, uri)) {
                return;
            }
            iVar.f32255z0 = bitmap4;
            iVar.f32198C0 = bitmap2;
            iVar.f32196A0 = uri;
            iVar.f32199D0 = this.f32268c;
            iVar.f32197B0 = true;
            iVar.q(SystemClock.uptimeMillis() - this.f32269d > 120);
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            this.f32269d = SystemClock.uptimeMillis();
            i iVar = i.this;
            iVar.f32197B0 = false;
            iVar.f32198C0 = null;
            iVar.f32199D0 = 0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class j extends MediaControllerCompat.a {
        public j() {
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public final void a(MediaMetadataCompat mediaMetadataCompat) {
            MediaDescriptionCompat mediaDescriptionCompatA = mediaMetadataCompat == null ? null : mediaMetadataCompat.a();
            i iVar = i.this;
            iVar.f32252x0 = mediaDescriptionCompatA;
            iVar.r();
            iVar.q(false);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public final void b(PlaybackStateCompat playbackStateCompat) {
            i iVar = i.this;
            iVar.f32250w0 = playbackStateCompat;
            iVar.q(false);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public final void c() {
            i iVar = i.this;
            MediaControllerCompat mediaControllerCompat = iVar.f32248u0;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.e(iVar.f32249v0);
                iVar.f32248u0 = null;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class k extends N4.m.a {
        public k() {
        }

        @Override // N4.m.a
        public final void onRouteChanged(N4.m mVar, N4.m.g gVar) {
            i.this.q(true);
        }

        @Override // N4.m.a
        public final void onRouteUnselected(N4.m mVar, N4.m.g gVar) {
            i.this.q(false);
        }

        @Override // N4.m.a
        public final void onRouteVolumeChanged(N4.m mVar, N4.m.g gVar) {
            i iVar = i.this;
            SeekBar seekBar = (SeekBar) iVar.f32247t0.get(gVar);
            int i10 = gVar.f12865p;
            int i11 = i.f32195R0;
            if (seekBar == null || iVar.f32242o0 == gVar) {
                return;
            }
            seekBar.setProgress(i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class l implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f32273a = new a();

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                i iVar = i.this;
                if (iVar.f32242o0 != null) {
                    iVar.f32242o0 = null;
                    if (iVar.f32200E0) {
                        iVar.q(iVar.f32201F0);
                    }
                }
            }
        }

        public l() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            if (z10) {
                N4.m.g gVar = (N4.m.g) seekBar.getTag();
                int i11 = i.f32195R0;
                gVar.j(i10);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            i iVar = i.this;
            if (iVar.f32242o0 != null) {
                iVar.f32240m0.removeCallbacks(this.f32273a);
            }
            iVar.f32242o0 = (N4.m.g) seekBar.getTag();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            i.this.f32240m0.postDelayed(this.f32273a, 500L);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class m extends ArrayAdapter<N4.m.g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f32276a;

        public m(Context context, ArrayList arrayList) {
            super(context, 0, arrayList);
            this.f32276a = s.c(context);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x00b7  */
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            i iVar = i.this;
            if (view == null) {
                view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mr_controller_volume_item, viewGroup, false);
            } else {
                i.n((LinearLayout) view.findViewById(R.id.volume_item_container), iVar.f32244q0);
                View viewFindViewById = view.findViewById(R.id.mr_volume_item_icon);
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                int i11 = iVar.f32243p0;
                layoutParams.width = i11;
                layoutParams.height = i11;
                viewFindViewById.setLayoutParams(layoutParams);
            }
            N4.m.g item = getItem(i10);
            if (item != null) {
                boolean z10 = item.f12857g;
                TextView textView = (TextView) view.findViewById(R.id.mr_name);
                textView.setEnabled(z10);
                textView.setText(item.f12854d);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) view.findViewById(R.id.mr_volume_slider);
                Context context = viewGroup.getContext();
                OverlayListView overlayListView = iVar.f32231g0;
                int iB = s.b(context);
                if (Color.alpha(iB) != 255) {
                    iB = p272n2.a.g(iB, ((Integer) overlayListView.getTag()).intValue());
                }
                mediaRouteVolumeSlider.a(iB, iB);
                mediaRouteVolumeSlider.setTag(item);
                iVar.f32247t0.put(item, mediaRouteVolumeSlider);
                mediaRouteVolumeSlider.b(!z10);
                mediaRouteVolumeSlider.setEnabled(z10);
                if (z10) {
                    if (iVar.f32224a0) {
                        if (((!item.e() || N4.m.h()) ? item.f12864o : 0) == 1) {
                            mediaRouteVolumeSlider.setMax(item.f12866q);
                            mediaRouteVolumeSlider.setProgress(item.f12865p);
                            mediaRouteVolumeSlider.setOnSeekBarChangeListener(iVar.f32241n0);
                        } else {
                            mediaRouteVolumeSlider.setMax(100);
                            mediaRouteVolumeSlider.setProgress(100);
                            mediaRouteVolumeSlider.setEnabled(false);
                        }
                    } else {
                        mediaRouteVolumeSlider.setMax(100);
                        mediaRouteVolumeSlider.setProgress(100);
                        mediaRouteVolumeSlider.setEnabled(false);
                    }
                }
                ((ImageView) view.findViewById(R.id.mr_volume_item_icon)).setAlpha(z10 ? 255 : (int) (this.f32276a * 255.0f));
                ((LinearLayout) view.findViewById(R.id.volume_item_container)).setVisibility(iVar.f32239l0.contains(item) ? 4 : 0);
                HashSet hashSet = iVar.f32236j0;
                if (hashSet != null && hashSet.contains(item)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    alphaAnimation.setDuration(0L);
                    alphaAnimation.setFillEnabled(true);
                    alphaAnimation.setFillAfter(true);
                    view.clearAnimation();
                    view.startAnimation(alphaAnimation);
                }
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public final boolean isEnabled(int i10) {
            return false;
        }
    }

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
        f32195R0 = (int) TimeUnit.SECONDS.toMillis(30L);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(Context context, int i10) {
        ContextThemeWrapper contextThemeWrapperA = s.a(i10, context, true);
        int iG = s.g(contextThemeWrapperA, R.attr.mediaRouteTheme);
        super(contextThemeWrapperA, iG == 0 ? s.e(contextThemeWrapperA) : iG);
        this.f32224a0 = true;
        this.f32216Q0 = new a();
        Context context2 = getContext();
        this.f32237k = context2;
        this.f32249v0 = new j();
        this.f32230g = N4.m.d(context2);
        this.f32225b0 = N4.m.h();
        this.f32232h = new k();
        this.f32235j = N4.m.g();
        o(N4.m.e());
        this.f32246s0 = context2.getResources().getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_padding_top);
        this.f32214P0 = (AccessibilityManager) context2.getSystemService("accessibility");
        this.f32212N0 = AnimationUtils.loadInterpolator(contextThemeWrapperA, R.interpolator.mr_linear_out_slow_in);
        this.f32213O0 = AnimationUtils.loadInterpolator(contextThemeWrapperA, R.interpolator.mr_fast_out_slow_in);
    }

    public static void n(View view, int i10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i10;
        view.setLayoutParams(layoutParams);
    }

    public final void f(View view, int i10) {
        g gVar = new g(view, view.getLayoutParams().height, i10);
        gVar.setDuration(this.f32206J0);
        gVar.setInterpolator(this.f32211M0);
        view.startAnimation(gVar);
    }

    public final boolean h() {
        return (this.f32252x0 == null && this.f32250w0 == null) ? false : true;
    }

    public final void i(boolean z10) {
        HashSet hashSet;
        int firstVisiblePosition = this.f32231g0.getFirstVisiblePosition();
        for (int i10 = 0; i10 < this.f32231g0.getChildCount(); i10++) {
            View childAt = this.f32231g0.getChildAt(i10);
            N4.m.g item = this.f32233h0.getItem(firstVisiblePosition + i10);
            if (!z10 || (hashSet = this.f32236j0) == null || !hashSet.contains(item)) {
                ((LinearLayout) childAt.findViewById(R.id.volume_item_container)).setVisibility(0);
                AnimationSet animationSet = new AnimationSet(true);
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
                alphaAnimation.setDuration(0L);
                animationSet.addAnimation(alphaAnimation);
                new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f).setDuration(0L);
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
            }
        }
        for (OverlayListView.a aVar : this.f32231g0.f32142a) {
            aVar.f32152j = true;
            aVar.f32153k = true;
            androidx.mediarouter.app.f fVar = aVar.l;
            if (fVar != null) {
                i iVar = fVar.f32192b;
                iVar.f32239l0.remove(fVar.f32191a);
                iVar.f32233h0.notifyDataSetChanged();
            }
        }
        if (z10) {
            return;
        }
        j(false);
    }

    public final void j(boolean z10) {
        this.f32236j0 = null;
        this.f32238k0 = null;
        this.f32204H0 = false;
        if (this.f32205I0) {
            this.f32205I0 = false;
            t(z10);
        }
        this.f32231g0.setEnabled(true);
    }

    public final int k(int i10, int i11) {
        float f10;
        float f11;
        if (i10 >= i11) {
            f10 = this.f32253y * i11;
            f11 = i10;
        } else {
            f10 = this.f32253y * 9.0f;
            f11 = 16.0f;
        }
        return (int) ((f10 / f11) + 0.5f);
    }

    public final int l(boolean z10) {
        if (!z10 && this.f32228e0.getVisibility() != 0) {
            return 0;
        }
        int paddingBottom = this.f32226c0.getPaddingBottom() + this.f32226c0.getPaddingTop();
        if (z10) {
            paddingBottom += this.f32227d0.getMeasuredHeight();
        }
        if (this.f32228e0.getVisibility() == 0) {
            paddingBottom += this.f32228e0.getMeasuredHeight();
        }
        return (z10 && this.f32228e0.getVisibility() == 0) ? this.f32229f0.getMeasuredHeight() + paddingBottom : paddingBottom;
    }

    public final boolean m() {
        N4.m.g gVar = this.f32235j;
        return gVar.e() && Collections.unmodifiableList(gVar.f12871v).size() > 1;
    }

    public final void o(MediaSessionCompat.Token token) {
        MediaControllerCompat mediaControllerCompat = this.f32248u0;
        j jVar = this.f32249v0;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.e(jVar);
            this.f32248u0 = null;
        }
        if (token != null && this.f32251x) {
            MediaControllerCompat mediaControllerCompat2 = new MediaControllerCompat(this.f32237k, token);
            this.f32248u0 = mediaControllerCompat2;
            mediaControllerCompat2.d(jVar, null);
            MediaMetadataCompat mediaMetadataCompatB = this.f32248u0.b();
            this.f32252x0 = mediaMetadataCompatB != null ? mediaMetadataCompatB.a() : null;
            this.f32250w0 = this.f32248u0.c();
            r();
            q(false);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f32251x = true;
        this.f32230g.a(N4.l.f12822c, this.f32232h, 2);
        o(N4.m.e());
    }

    @Override // androidx.appcompat.app.d, p212k.r, p089e.m, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        setContentView(R.layout.mr_controller_material_dialog_b);
        findViewById(android.R.id.button3).setVisibility(8);
        h hVar = new h();
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.mr_expandable_area);
        this.f32217T = frameLayout;
        frameLayout.setOnClickListener(new b());
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mr_dialog_area);
        this.f32218U = linearLayout;
        linearLayout.setOnClickListener(new c());
        Context context = this.f32237k;
        int iF = s.f(context, R.attr.colorPrimary);
        if (p272n2.a.d(iF, s.f(context, android.R.attr.colorBackground)) < 3.0d) {
            iF = s.f(context, R.attr.colorAccent);
        }
        Button button = (Button) findViewById(android.R.id.button2);
        this.f32203H = button;
        button.setText(R.string.mr_controller_disconnect);
        this.f32203H.setTextColor(iF);
        this.f32203H.setOnClickListener(hVar);
        Button button2 = (Button) findViewById(android.R.id.button1);
        this.f32208L = button2;
        button2.setText(R.string.mr_controller_stop_casting);
        this.f32208L.setTextColor(iF);
        this.f32208L.setOnClickListener(hVar);
        this.f32223Z = (TextView) findViewById(R.id.mr_name);
        ((ImageButton) findViewById(R.id.mr_close)).setOnClickListener(hVar);
        this.f32219V = (FrameLayout) findViewById(R.id.mr_default_control);
        d dVar = new d();
        ImageView imageView = (ImageView) findViewById(R.id.mr_art);
        this.f32220W = imageView;
        imageView.setOnClickListener(dVar);
        findViewById(R.id.mr_control_title_container).setOnClickListener(dVar);
        this.f32226c0 = (LinearLayout) findViewById(R.id.mr_media_main_control);
        this.f32229f0 = findViewById(R.id.mr_control_divider);
        this.f32227d0 = (RelativeLayout) findViewById(R.id.mr_playback_control);
        this.f32221X = (TextView) findViewById(R.id.mr_control_title);
        this.f32222Y = (TextView) findViewById(R.id.mr_control_subtitle);
        ImageButton imageButton = (ImageButton) findViewById(R.id.mr_control_playback_ctrl);
        this.f32210M = imageButton;
        imageButton.setOnClickListener(hVar);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.mr_volume_control);
        this.f32228e0 = linearLayout2;
        linearLayout2.setVisibility(8);
        SeekBar seekBar = (SeekBar) findViewById(R.id.mr_volume_slider);
        this.f32240m0 = seekBar;
        N4.m.g gVar = this.f32235j;
        seekBar.setTag(gVar);
        l lVar = new l();
        this.f32241n0 = lVar;
        this.f32240m0.setOnSeekBarChangeListener(lVar);
        this.f32231g0 = (OverlayListView) findViewById(R.id.mr_volume_group_list);
        this.f32234i0 = new ArrayList();
        m mVar = new m(this.f32231g0.getContext(), this.f32234i0);
        this.f32233h0 = mVar;
        this.f32231g0.setAdapter((ListAdapter) mVar);
        this.f32239l0 = new HashSet();
        LinearLayout linearLayout3 = this.f32226c0;
        OverlayListView overlayListView = this.f32231g0;
        boolean zM = m();
        int iF2 = s.f(context, R.attr.colorPrimary);
        int iF3 = s.f(context, R.attr.colorPrimaryDark);
        if (zM && s.b(context) == -570425344) {
            iF3 = iF2;
            iF2 = -1;
        }
        linearLayout3.setBackgroundColor(iF2);
        overlayListView.setBackgroundColor(iF3);
        linearLayout3.setTag(Integer.valueOf(iF2));
        overlayListView.setTag(Integer.valueOf(iF3));
        MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) this.f32240m0;
        LinearLayout linearLayout4 = this.f32226c0;
        int iB = s.b(context);
        if (Color.alpha(iB) != 255) {
            iB = p272n2.a.g(iB, ((Integer) linearLayout4.getTag()).intValue());
        }
        mediaRouteVolumeSlider.a(iB, iB);
        HashMap map = new HashMap();
        this.f32247t0 = map;
        map.put(gVar, this.f32240m0);
        MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) findViewById(R.id.mr_group_expand_collapse);
        this.f32215Q = mediaRouteExpandCollapseButton;
        mediaRouteExpandCollapseButton.f32135j = new e();
        this.f32211M0 = this.f32202G0 ? this.f32212N0 : this.f32213O0;
        this.f32206J0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_animation_duration_ms);
        this.f32207K0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_fade_in_duration_ms);
        this.f32209L0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_fade_out_duration_ms);
        this.l = true;
        s();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f32230g.j(this.f32232h);
        o(null);
        this.f32251x = false;
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.app.d, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 25 && i10 != 24) {
            return super.onKeyDown(i10, keyEvent);
        }
        if (this.f32225b0 || !this.f32202G0) {
            this.f32235j.k(i10 == 25 ? -1 : 1);
        }
        return true;
    }

    @Override // androidx.appcompat.app.d, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 == 25 || i10 == 24) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0159  */
    /* JADX WARN: Code duplicated, block: B:107:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0178  */
    /* JADX WARN: Code duplicated, block: B:111:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x018c  */
    /* JADX WARN: Code duplicated, block: B:115:0x019e  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:87:0x013a  */
    /* JADX WARN: Code duplicated, block: B:88:0x013c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0144  */
    /* JADX WARN: Code duplicated, block: B:92:0x0146  */
    /* JADX WARN: Code duplicated, block: B:95:0x014e  */
    public final void q(boolean z10) {
        boolean z11;
        boolean z12;
        int i10;
        int i11;
        PlaybackStateCompat playbackStateCompat;
        int i12;
        boolean z13;
        Context context;
        int i13;
        int i14;
        boolean z14 = true;
        if (this.f32242o0 != null) {
            this.f32200E0 = true;
            this.f32201F0 = z10 | this.f32201F0;
            return;
        }
        this.f32200E0 = false;
        this.f32201F0 = false;
        N4.m.g gVar = this.f32235j;
        if (!gVar.g() || gVar.d()) {
            dismiss();
            return;
        }
        if (this.l) {
            this.f32223Z.setText(gVar.f12854d);
            this.f32203H.setVisibility(gVar.f12860j ? 0 : 8);
            if (this.f32197B0) {
                Bitmap bitmap = this.f32198C0;
                if (bitmap == null || !bitmap.isRecycled()) {
                    this.f32220W.setImageBitmap(this.f32198C0);
                    this.f32220W.setBackgroundColor(this.f32199D0);
                } else {
                    Objects.toString(this.f32198C0);
                }
                this.f32197B0 = false;
                this.f32198C0 = null;
                this.f32199D0 = 0;
            }
            boolean z15 = this.f32225b0;
            if (!z15 && m()) {
                this.f32228e0.setVisibility(8);
                this.f32202G0 = true;
                this.f32231g0.setVisibility(0);
                this.f32211M0 = this.f32202G0 ? this.f32212N0 : this.f32213O0;
                t(false);
            } else if ((!this.f32202G0 || z15) && this.f32224a0) {
                if (((!gVar.e() || N4.m.h()) ? gVar.f12864o : 0) != 1) {
                    this.f32228e0.setVisibility(8);
                } else if (this.f32228e0.getVisibility() == 8) {
                    this.f32228e0.setVisibility(0);
                    this.f32240m0.setMax(gVar.f12866q);
                    this.f32240m0.setProgress(gVar.f12865p);
                    this.f32215Q.setVisibility(m() ? 0 : 8);
                }
            } else {
                this.f32228e0.setVisibility(8);
            }
            if (h()) {
                MediaDescriptionCompat mediaDescriptionCompat = this.f32252x0;
                CharSequence charSequence = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f29187b;
                boolean zIsEmpty = TextUtils.isEmpty(charSequence);
                MediaDescriptionCompat mediaDescriptionCompat2 = this.f32252x0;
                CharSequence charSequence2 = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.f29188c : null;
                boolean zIsEmpty2 = TextUtils.isEmpty(charSequence2);
                if (gVar.f12867r != -1) {
                    this.f32221X.setText(R.string.mr_controller_casting_screen);
                } else {
                    PlaybackStateCompat playbackStateCompat2 = this.f32250w0;
                    if (playbackStateCompat2 == null || playbackStateCompat2.f29251a == 0) {
                        this.f32221X.setText(R.string.mr_controller_no_media_selected);
                    } else {
                        if (zIsEmpty && zIsEmpty2) {
                            this.f32221X.setText(R.string.mr_controller_no_info_available);
                        } else {
                            if (zIsEmpty) {
                                z11 = false;
                            } else {
                                this.f32221X.setText(charSequence);
                                z11 = true;
                            }
                            if (zIsEmpty2) {
                                z12 = false;
                            } else {
                                this.f32222Y.setText(charSequence2);
                                z12 = true;
                            }
                        }
                        TextView textView = this.f32221X;
                        if (z11) {
                            i10 = 0;
                        } else {
                            i10 = 8;
                        }
                        textView.setVisibility(i10);
                        TextView textView2 = this.f32222Y;
                        if (z12) {
                            i11 = 0;
                        } else {
                            i11 = 8;
                        }
                        textView2.setVisibility(i11);
                        playbackStateCompat = this.f32250w0;
                        if (playbackStateCompat != null) {
                            i12 = playbackStateCompat.f29251a;
                            if (i12 != 6 || i12 == 3) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            context = this.f32210M.getContext();
                            if (!z13 && (this.f32250w0.f29255e & 514) != 0) {
                                i13 = R.attr.mediaRoutePauseDrawable;
                                i14 = R.string.mr_controller_pause;
                            } else if (!z13 && (this.f32250w0.f29255e & 1) != 0) {
                                i13 = R.attr.mediaRouteStopDrawable;
                                i14 = R.string.mr_controller_stop;
                            } else if (!z13 || (this.f32250w0.f29255e & 516) == 0) {
                                z14 = false;
                                i13 = 0;
                                i14 = 0;
                            } else {
                                i13 = R.attr.mediaRoutePlayDrawable;
                                i14 = R.string.mr_controller_play;
                            }
                            this.f32210M.setVisibility(z14 ? 0 : 8);
                            if (z14) {
                                this.f32210M.setImageResource(s.g(context, i13));
                                this.f32210M.setContentDescription(context.getResources().getText(i14));
                            }
                        }
                    }
                }
                z12 = false;
                z11 = true;
                TextView textView3 = this.f32221X;
                if (z11) {
                    i10 = 0;
                } else {
                    i10 = 8;
                }
                textView3.setVisibility(i10);
                TextView textView4 = this.f32222Y;
                if (z12) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                textView4.setVisibility(i11);
                playbackStateCompat = this.f32250w0;
                if (playbackStateCompat != null) {
                    i12 = playbackStateCompat.f29251a;
                    if (i12 != 6) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    context = this.f32210M.getContext();
                    if (!z13) {
                        if (!z13) {
                            if (z13) {
                                z14 = false;
                                i13 = 0;
                                i14 = 0;
                            } else {
                                z14 = false;
                                i13 = 0;
                                i14 = 0;
                            }
                        } else if (z13) {
                            z14 = false;
                            i13 = 0;
                            i14 = 0;
                        } else {
                            z14 = false;
                            i13 = 0;
                            i14 = 0;
                        }
                    } else if (!z13) {
                        if (z13) {
                            z14 = false;
                            i13 = 0;
                            i14 = 0;
                        } else {
                            z14 = false;
                            i13 = 0;
                            i14 = 0;
                        }
                    } else if (z13) {
                        z14 = false;
                        i13 = 0;
                        i14 = 0;
                    } else {
                        z14 = false;
                        i13 = 0;
                        i14 = 0;
                    }
                    this.f32210M.setVisibility(z14 ? 0 : 8);
                    if (z14) {
                        this.f32210M.setImageResource(s.g(context, i13));
                        this.f32210M.setContentDescription(context.getResources().getText(i14));
                    }
                }
            }
            t(z10);
        }
    }

    public final void r() {
        MediaDescriptionCompat mediaDescriptionCompat = this.f32252x0;
        Bitmap bitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f29190e;
        Uri uri = mediaDescriptionCompat != null ? mediaDescriptionCompat.f29191f : null;
        AsyncTaskC0380i asyncTaskC0380i = this.f32254y0;
        Bitmap bitmap2 = asyncTaskC0380i == null ? this.f32255z0 : asyncTaskC0380i.f32266a;
        Uri uri2 = asyncTaskC0380i == null ? this.f32196A0 : asyncTaskC0380i.f32267b;
        if (bitmap2 == bitmap) {
            if (bitmap2 != null) {
                return;
            }
            if (uri2 != null && uri2.equals(uri)) {
                return;
            }
            if (uri2 == null && uri == null) {
                return;
            }
        }
        if (!m() || this.f32225b0) {
            AsyncTaskC0380i asyncTaskC0380i2 = this.f32254y0;
            if (asyncTaskC0380i2 != null) {
                asyncTaskC0380i2.cancel(true);
            }
            AsyncTaskC0380i asyncTaskC0380i3 = new AsyncTaskC0380i();
            this.f32254y0 = asyncTaskC0380i3;
            asyncTaskC0380i3.execute(new Void[0]);
        }
    }

    public final void s() {
        Context context = this.f32237k;
        int iA = n.a(context);
        getWindow().setLayout(iA, -2);
        View decorView = getWindow().getDecorView();
        this.f32253y = (iA - decorView.getPaddingLeft()) - decorView.getPaddingRight();
        Resources resources = context.getResources();
        this.f32243p0 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_item_icon_size);
        this.f32244q0 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_item_height);
        this.f32245r0 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_max_height);
        this.f32255z0 = null;
        this.f32196A0 = null;
        r();
        q(false);
    }

    public final void t(boolean z10) {
        this.f32219V.requestLayout();
        this.f32219V.getViewTreeObserver().addOnGlobalLayoutListener(new f(z10));
    }

    public final void u(boolean z10) {
        int i10 = 0;
        this.f32229f0.setVisibility((this.f32228e0.getVisibility() == 0 && z10) ? 0 : 8);
        LinearLayout linearLayout = this.f32226c0;
        if (this.f32228e0.getVisibility() == 8 && !z10) {
            i10 = 8;
        }
        linearLayout.setVisibility(i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }
}
