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
import androidx.appcompat.app.DialogInterfaceC8598d;
import com.apple.android.music.R;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.C16311C;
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
import p278N4.C3831l;
import p278N4.C3832m;
import p442V4.C7042b;
import p771n2.C20727a;

/* JADX INFO: renamed from: androidx.mediarouter.app.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class DialogC9254i extends DialogInterfaceC8598d {

    /* JADX INFO: renamed from: R0 */
    public static final int f32681R0;

    /* JADX INFO: renamed from: A0 */
    public Uri f32682A0;

    /* JADX INFO: renamed from: B0 */
    public boolean f32683B0;

    /* JADX INFO: renamed from: C0 */
    public Bitmap f32684C0;

    /* JADX INFO: renamed from: D0 */
    public int f32685D0;

    /* JADX INFO: renamed from: E0 */
    public boolean f32686E0;

    /* JADX INFO: renamed from: F0 */
    public boolean f32687F0;

    /* JADX INFO: renamed from: G0 */
    public boolean f32688G0;

    /* JADX INFO: renamed from: H */
    public Button f32689H;

    /* JADX INFO: renamed from: H0 */
    public boolean f32690H0;

    /* JADX INFO: renamed from: I0 */
    public boolean f32691I0;

    /* JADX INFO: renamed from: J0 */
    public int f32692J0;

    /* JADX INFO: renamed from: K0 */
    public int f32693K0;

    /* JADX INFO: renamed from: L */
    public Button f32694L;

    /* JADX INFO: renamed from: L0 */
    public int f32695L0;

    /* JADX INFO: renamed from: M */
    public ImageButton f32696M;

    /* JADX INFO: renamed from: M0 */
    public Interpolator f32697M0;

    /* JADX INFO: renamed from: N0 */
    public final Interpolator f32698N0;

    /* JADX INFO: renamed from: O0 */
    public final Interpolator f32699O0;

    /* JADX INFO: renamed from: P0 */
    public final AccessibilityManager f32700P0;

    /* JADX INFO: renamed from: Q */
    public MediaRouteExpandCollapseButton f32701Q;

    /* JADX INFO: renamed from: Q0 */
    public final a f32702Q0;

    /* JADX INFO: renamed from: T */
    public FrameLayout f32703T;

    /* JADX INFO: renamed from: U */
    public LinearLayout f32704U;

    /* JADX INFO: renamed from: V */
    public FrameLayout f32705V;

    /* JADX INFO: renamed from: W */
    public ImageView f32706W;

    /* JADX INFO: renamed from: X */
    public TextView f32707X;

    /* JADX INFO: renamed from: Y */
    public TextView f32708Y;

    /* JADX INFO: renamed from: Z */
    public TextView f32709Z;

    /* JADX INFO: renamed from: a0 */
    public final boolean f32710a0;

    /* JADX INFO: renamed from: b0 */
    public final boolean f32711b0;

    /* JADX INFO: renamed from: c0 */
    public LinearLayout f32712c0;

    /* JADX INFO: renamed from: d0 */
    public RelativeLayout f32713d0;

    /* JADX INFO: renamed from: e0 */
    public LinearLayout f32714e0;

    /* JADX INFO: renamed from: f0 */
    public View f32715f0;

    /* JADX INFO: renamed from: g */
    public final C3832m f32716g;

    /* JADX INFO: renamed from: g0 */
    public OverlayListView f32717g0;

    /* JADX INFO: renamed from: h */
    public final k f32718h;

    /* JADX INFO: renamed from: h0 */
    public m f32719h0;

    /* JADX INFO: renamed from: i0 */
    public ArrayList f32720i0;

    /* JADX INFO: renamed from: j */
    public final C3832m.g f32721j;

    /* JADX INFO: renamed from: j0 */
    public HashSet f32722j0;

    /* JADX INFO: renamed from: k */
    public final Context f32723k;

    /* JADX INFO: renamed from: k0 */
    public HashSet f32724k0;

    /* JADX INFO: renamed from: l */
    public boolean f32725l;

    /* JADX INFO: renamed from: l0 */
    public HashSet f32726l0;

    /* JADX INFO: renamed from: m0 */
    public SeekBar f32727m0;

    /* JADX INFO: renamed from: n0 */
    public l f32728n0;

    /* JADX INFO: renamed from: o0 */
    public C3832m.g f32729o0;

    /* JADX INFO: renamed from: p0 */
    public int f32730p0;

    /* JADX INFO: renamed from: q0 */
    public int f32731q0;

    /* JADX INFO: renamed from: r0 */
    public int f32732r0;

    /* JADX INFO: renamed from: s0 */
    public final int f32733s0;

    /* JADX INFO: renamed from: t0 */
    public HashMap f32734t0;

    /* JADX INFO: renamed from: u0 */
    public MediaControllerCompat f32735u0;

    /* JADX INFO: renamed from: v0 */
    public final j f32736v0;

    /* JADX INFO: renamed from: w0 */
    public PlaybackStateCompat f32737w0;

    /* JADX INFO: renamed from: x */
    public boolean f32738x;

    /* JADX INFO: renamed from: x0 */
    public MediaDescriptionCompat f32739x0;

    /* JADX INFO: renamed from: y */
    public int f32740y;

    /* JADX INFO: renamed from: y0 */
    public i f32741y0;

    /* JADX INFO: renamed from: z0 */
    public Bitmap f32742z0;

    /* JADX INFO: renamed from: androidx.mediarouter.app.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            DialogC9254i dialogC9254i = DialogC9254i.this;
            dialogC9254i.m13061i(true);
            dialogC9254i.f32717g0.requestLayout();
            dialogC9254i.f32717g0.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC9252g(dialogC9254i));
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DialogC9254i.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.i$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PendingIntent sessionActivity;
            DialogC9254i dialogC9254i = DialogC9254i.this;
            MediaControllerCompat mediaControllerCompat = dialogC9254i.f32735u0;
            if (mediaControllerCompat == null || (sessionActivity = mediaControllerCompat.f29621a.f29623a.getSessionActivity()) == null) {
                return;
            }
            try {
                sessionActivity.send();
                dialogC9254i.dismiss();
            } catch (PendingIntent.CanceledException unused) {
                sessionActivity.toString();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.i$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DialogC9254i dialogC9254i = DialogC9254i.this;
            boolean z10 = dialogC9254i.f32688G0;
            dialogC9254i.f32688G0 = !z10;
            if (!z10) {
                dialogC9254i.f32717g0.setVisibility(0);
            }
            dialogC9254i.f32697M0 = dialogC9254i.f32688G0 ? dialogC9254i.f32698N0 : dialogC9254i.f32699O0;
            dialogC9254i.m13070t(true);
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.i$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f32747a;

        public f(boolean z10) {
            this.f32747a = z10;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            int iM13063k;
            HashMap map;
            HashMap map2;
            Bitmap bitmap;
            DialogC9254i dialogC9254i = DialogC9254i.this;
            dialogC9254i.f32705V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            if (dialogC9254i.f32690H0) {
                dialogC9254i.f32691I0 = true;
                return;
            }
            int i10 = dialogC9254i.f32712c0.getLayoutParams().height;
            DialogC9254i.m13058n(dialogC9254i.f32712c0, -1);
            dialogC9254i.m13071u(dialogC9254i.m13060h());
            View decorView = dialogC9254i.getWindow().getDecorView();
            decorView.measure(View.MeasureSpec.makeMeasureSpec(dialogC9254i.getWindow().getAttributes().width, C16311C.BUFFER_FLAG_ENCRYPTED), 0);
            DialogC9254i.m13058n(dialogC9254i.f32712c0, i10);
            if (!(dialogC9254i.f32706W.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) dialogC9254i.f32706W.getDrawable()).getBitmap()) == null) {
                iM13063k = 0;
            } else {
                iM13063k = dialogC9254i.m13063k(bitmap.getWidth(), bitmap.getHeight());
                dialogC9254i.f32706W.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
            }
            int iM13064l = dialogC9254i.m13064l(dialogC9254i.m13060h());
            int size = dialogC9254i.f32720i0.size();
            boolean zM13065m = dialogC9254i.m13065m();
            C3832m.g gVar = dialogC9254i.f32721j;
            int size2 = zM13065m ? Collections.unmodifiableList(gVar.f13031v).size() * dialogC9254i.f32731q0 : 0;
            if (size > 0) {
                size2 += dialogC9254i.f32733s0;
            }
            int iMin = Math.min(size2, dialogC9254i.f32732r0);
            if (!dialogC9254i.f32688G0) {
                iMin = 0;
            }
            int iMax = Math.max(iM13063k, iMin) + iM13064l;
            Rect rect = new Rect();
            decorView.getWindowVisibleDisplayFrame(rect);
            int iHeight = rect.height() - (dialogC9254i.f32704U.getMeasuredHeight() - dialogC9254i.f32705V.getMeasuredHeight());
            if (iM13063k <= 0 || iMax > iHeight) {
                if (dialogC9254i.f32712c0.getMeasuredHeight() + dialogC9254i.f32717g0.getLayoutParams().height >= dialogC9254i.f32705V.getMeasuredHeight()) {
                    dialogC9254i.f32706W.setVisibility(8);
                }
                iMax = iMin + iM13064l;
                iM13063k = 0;
            } else {
                dialogC9254i.f32706W.setVisibility(0);
                DialogC9254i.m13058n(dialogC9254i.f32706W, iM13063k);
            }
            if (!dialogC9254i.m13060h() || iMax > iHeight) {
                dialogC9254i.f32713d0.setVisibility(8);
            } else {
                dialogC9254i.f32713d0.setVisibility(0);
            }
            dialogC9254i.m13071u(dialogC9254i.f32713d0.getVisibility() == 0);
            int iM13064l2 = dialogC9254i.m13064l(dialogC9254i.f32713d0.getVisibility() == 0);
            int iMax2 = Math.max(iM13063k, iMin) + iM13064l2;
            if (iMax2 > iHeight) {
                iMin -= iMax2 - iHeight;
            } else {
                iHeight = iMax2;
            }
            dialogC9254i.f32712c0.clearAnimation();
            dialogC9254i.f32717g0.clearAnimation();
            dialogC9254i.f32705V.clearAnimation();
            boolean z10 = this.f32747a;
            if (z10) {
                dialogC9254i.m13059f(dialogC9254i.f32712c0, iM13064l2);
                dialogC9254i.m13059f(dialogC9254i.f32717g0, iMin);
                dialogC9254i.m13059f(dialogC9254i.f32705V, iHeight);
            } else {
                DialogC9254i.m13058n(dialogC9254i.f32712c0, iM13064l2);
                DialogC9254i.m13058n(dialogC9254i.f32717g0, iMin);
                DialogC9254i.m13058n(dialogC9254i.f32705V, iHeight);
            }
            DialogC9254i.m13058n(dialogC9254i.f32703T, rect.height());
            List listUnmodifiableList = Collections.unmodifiableList(gVar.f13031v);
            if (listUnmodifiableList.isEmpty()) {
                dialogC9254i.f32720i0.clear();
                dialogC9254i.f32719h0.notifyDataSetChanged();
                return;
            }
            if (new HashSet(dialogC9254i.f32720i0).equals(new HashSet(listUnmodifiableList))) {
                dialogC9254i.f32719h0.notifyDataSetChanged();
                return;
            }
            if (z10) {
                OverlayListView overlayListView = dialogC9254i.f32717g0;
                m mVar = dialogC9254i.f32719h0;
                map = new HashMap();
                int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
                for (int i11 = 0; i11 < overlayListView.getChildCount(); i11++) {
                    C3832m.g item = mVar.getItem(firstVisiblePosition + i11);
                    View childAt = overlayListView.getChildAt(i11);
                    map.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
                }
            } else {
                map = null;
            }
            if (z10) {
                OverlayListView overlayListView2 = dialogC9254i.f32717g0;
                m mVar2 = dialogC9254i.f32719h0;
                map2 = new HashMap();
                int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
                for (int i12 = 0; i12 < overlayListView2.getChildCount(); i12++) {
                    C3832m.g item2 = mVar2.getItem(firstVisiblePosition2 + i12);
                    View childAt2 = overlayListView2.getChildAt(i12);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                    childAt2.draw(new Canvas(bitmapCreateBitmap));
                    map2.put(item2, new BitmapDrawable(dialogC9254i.f32723k.getResources(), bitmapCreateBitmap));
                }
            } else {
                map2 = null;
            }
            ArrayList arrayList = dialogC9254i.f32720i0;
            HashSet hashSet = new HashSet(listUnmodifiableList);
            hashSet.removeAll(arrayList);
            dialogC9254i.f32722j0 = hashSet;
            HashSet hashSet2 = new HashSet(dialogC9254i.f32720i0);
            hashSet2.removeAll(listUnmodifiableList);
            dialogC9254i.f32724k0 = hashSet2;
            dialogC9254i.f32720i0.addAll(0, dialogC9254i.f32722j0);
            dialogC9254i.f32720i0.removeAll(dialogC9254i.f32724k0);
            dialogC9254i.f32719h0.notifyDataSetChanged();
            if (z10 && dialogC9254i.f32688G0) {
                if (dialogC9254i.f32724k0.size() + dialogC9254i.f32722j0.size() > 0) {
                    dialogC9254i.f32717g0.setEnabled(false);
                    dialogC9254i.f32717g0.requestLayout();
                    dialogC9254i.f32690H0 = true;
                    dialogC9254i.f32717g0.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC9255j(dialogC9254i, map, map2));
                    return;
                }
            }
            dialogC9254i.f32722j0 = null;
            dialogC9254i.f32724k0 = null;
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.i$g */
    /* JADX INFO: compiled from: MusicApp */
    public class g extends Animation {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f32749a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f32750b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f32751c;

        public g(View view, int i10, int i11) {
            this.f32749a = i10;
            this.f32750b = i11;
            this.f32751c = view;
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f10, Transformation transformation) {
            int i10 = this.f32750b;
            int i11 = this.f32749a;
            DialogC9254i.m13058n(this.f32751c, i11 - ((int) ((i11 - i10) * f10)));
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.i$h */
    /* JADX INFO: compiled from: MusicApp */
    public final class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int i10;
            PlaybackStateCompat playbackStateCompat;
            int id2 = view.getId();
            DialogC9254i dialogC9254i = DialogC9254i.this;
            if (id2 == 16908313 || id2 == 16908314) {
                if (dialogC9254i.f32721j.m5904g()) {
                    i10 = id2 == 16908313 ? 2 : 1;
                    dialogC9254i.f32716g.getClass();
                    C3832m.m5888m(i10);
                }
                dialogC9254i.dismiss();
                return;
            }
            if (id2 != R.id.mr_control_playback_ctrl) {
                if (id2 == R.id.mr_close) {
                    dialogC9254i.dismiss();
                    return;
                }
                return;
            }
            MediaControllerCompat mediaControllerCompat = dialogC9254i.f32735u0;
            if (mediaControllerCompat == null || (playbackStateCompat = dialogC9254i.f32737w0) == null) {
                return;
            }
            int i11 = 0;
            i10 = playbackStateCompat.f29667a != 3 ? 0 : 1;
            if (i10 != 0 && (playbackStateCompat.f29671e & 514) != 0) {
                mediaControllerCompat.f29621a.f29623a.getTransportControls().pause();
                i11 = R.string.mr_controller_pause;
            } else if (i10 != 0 && (playbackStateCompat.f29671e & 1) != 0) {
                mediaControllerCompat.f29621a.f29623a.getTransportControls().stop();
                i11 = R.string.mr_controller_stop;
            } else if (i10 == 0 && (playbackStateCompat.f29671e & 516) != 0) {
                mediaControllerCompat.f29621a.f29623a.getTransportControls().play();
                i11 = R.string.mr_controller_play;
            }
            AccessibilityManager accessibilityManager = dialogC9254i.f32700P0;
            if (accessibilityManager == null || !accessibilityManager.isEnabled() || i11 == 0) {
                return;
            }
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
            accessibilityEventObtain.setPackageName(dialogC9254i.f32723k.getPackageName());
            accessibilityEventObtain.setClassName(h.class.getName());
            accessibilityEventObtain.getText().add(dialogC9254i.f32723k.getString(i11));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.i$i */
    /* JADX INFO: compiled from: MusicApp */
    public class i extends AsyncTask<Void, Void, Bitmap> {

        /* JADX INFO: renamed from: a */
        public final Bitmap f32753a;

        /* JADX INFO: renamed from: b */
        public final Uri f32754b;

        /* JADX INFO: renamed from: c */
        public int f32755c;

        /* JADX INFO: renamed from: d */
        public long f32756d;

        public i() {
            MediaDescriptionCompat mediaDescriptionCompat = DialogC9254i.this.f32739x0;
            Bitmap bitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f29606e;
            if (bitmap != null && bitmap.isRecycled()) {
                bitmap = null;
            }
            this.f32753a = bitmap;
            MediaDescriptionCompat mediaDescriptionCompat2 = DialogC9254i.this.f32739x0;
            this.f32754b = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.f29607f : null;
        }

        /* JADX INFO: renamed from: a */
        public final BufferedInputStream m13072a(Uri uri) throws IOException {
            InputStream inputStreamOpenInputStream;
            String lowerCase = uri.getScheme().toLowerCase();
            if ("android.resource".equals(lowerCase) || GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equals(lowerCase) || "file".equals(lowerCase)) {
                inputStreamOpenInputStream = DialogC9254i.this.f32723k.getContentResolver().openInputStream(uri);
            } else {
                URLConnection uRLConnectionOpenConnection = new URL(uri.toString()).openConnection();
                int i10 = DialogC9254i.f32681R0;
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
            BufferedInputStream bufferedInputStreamM13072a;
            InputStream inputStream2 = null;
            Bitmap bitmapDecodeStream = this.f32753a;
            if (bitmapDecodeStream == null) {
                Uri uri = this.f32754b;
                try {
                    if (uri != null) {
                        try {
                            bufferedInputStreamM13072a = m13072a(uri);
                            try {
                                try {
                                    if (bufferedInputStreamM13072a == null) {
                                        Objects.toString(uri);
                                        if (bufferedInputStreamM13072a == null) {
                                            return null;
                                        }
                                    } else {
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inJustDecodeBounds = true;
                                        BitmapFactory.decodeStream(bufferedInputStreamM13072a, null, options);
                                        if (options.outWidth != 0 && options.outHeight != 0) {
                                            try {
                                                bufferedInputStreamM13072a.reset();
                                            } catch (IOException unused) {
                                                bufferedInputStreamM13072a.close();
                                                bufferedInputStreamM13072a = m13072a(uri);
                                                if (bufferedInputStreamM13072a == null) {
                                                    Objects.toString(uri);
                                                    if (bufferedInputStreamM13072a == null) {
                                                        return null;
                                                    }
                                                }
                                                bufferedInputStreamM13072a.close();
                                                return null;
                                            }
                                            options.inJustDecodeBounds = false;
                                            options.inSampleSize = Math.max(1, Integer.highestOneBit(options.outHeight / DialogC9254i.this.m13063k(options.outWidth, options.outHeight)));
                                            if (isCancelled()) {
                                                bufferedInputStreamM13072a.close();
                                                return null;
                                            }
                                            bitmapDecodeStream = BitmapFactory.decodeStream(bufferedInputStreamM13072a, null, options);
                                            try {
                                                bufferedInputStreamM13072a.close();
                                            } catch (IOException unused2) {
                                            }
                                        }
                                    }
                                    bufferedInputStreamM13072a.close();
                                    return null;
                                } catch (IOException unused3) {
                                    return null;
                                }
                            } catch (IOException unused4) {
                                Objects.toString(uri);
                                if (bufferedInputStreamM13072a != null) {
                                    try {
                                        bufferedInputStreamM13072a.close();
                                    } catch (IOException unused5) {
                                    }
                                }
                                bitmapDecodeStream = null;
                            }
                        } catch (IOException unused6) {
                            bufferedInputStreamM13072a = null;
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
                C7042b.b bVar = new C7042b.b(bitmapDecodeStream);
                bVar.f23781c = 1;
                ArrayList arrayList = bVar.m9549a().f23775a;
                this.f32755c = Collections.unmodifiableList(arrayList).isEmpty() ? 0 : ((C7042b.d) Collections.unmodifiableList(arrayList).get(0)).f23788d;
            }
            return bitmapDecodeStream;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            DialogC9254i dialogC9254i = DialogC9254i.this;
            dialogC9254i.f32741y0 = null;
            Bitmap bitmap3 = dialogC9254i.f32742z0;
            Bitmap bitmap4 = this.f32753a;
            boolean zEquals = Objects.equals(bitmap3, bitmap4);
            Uri uri = this.f32754b;
            if (zEquals && Objects.equals(dialogC9254i.f32682A0, uri)) {
                return;
            }
            dialogC9254i.f32742z0 = bitmap4;
            dialogC9254i.f32684C0 = bitmap2;
            dialogC9254i.f32682A0 = uri;
            dialogC9254i.f32685D0 = this.f32755c;
            dialogC9254i.f32683B0 = true;
            dialogC9254i.m13067q(SystemClock.uptimeMillis() - this.f32756d > 120);
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            this.f32756d = SystemClock.uptimeMillis();
            DialogC9254i dialogC9254i = DialogC9254i.this;
            dialogC9254i.f32683B0 = false;
            dialogC9254i.f32684C0 = null;
            dialogC9254i.f32685D0 = 0;
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.i$j */
    /* JADX INFO: compiled from: MusicApp */
    public final class j extends MediaControllerCompat.AbstractC8568a {
        public j() {
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC8568a
        /* JADX INFO: renamed from: a */
        public final void mo11099a(MediaMetadataCompat mediaMetadataCompat) {
            MediaDescriptionCompat mediaDescriptionCompatM11073a = mediaMetadataCompat == null ? null : mediaMetadataCompat.m11073a();
            DialogC9254i dialogC9254i = DialogC9254i.this;
            dialogC9254i.f32739x0 = mediaDescriptionCompatM11073a;
            dialogC9254i.m13068r();
            dialogC9254i.m13067q(false);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC8568a
        /* JADX INFO: renamed from: b */
        public final void mo11100b(PlaybackStateCompat playbackStateCompat) {
            DialogC9254i dialogC9254i = DialogC9254i.this;
            dialogC9254i.f32737w0 = playbackStateCompat;
            dialogC9254i.m13067q(false);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC8568a
        /* JADX INFO: renamed from: c */
        public final void mo11101c() {
            DialogC9254i dialogC9254i = DialogC9254i.this;
            MediaControllerCompat mediaControllerCompat = dialogC9254i.f32735u0;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.m11090e(dialogC9254i.f32736v0);
                dialogC9254i.f32735u0 = null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.i$k */
    /* JADX INFO: compiled from: MusicApp */
    public final class k extends C3832m.a {
        public k() {
        }

        @Override // p278N4.C3832m.a
        public final void onRouteChanged(C3832m c3832m, C3832m.g gVar) {
            DialogC9254i.this.m13067q(true);
        }

        @Override // p278N4.C3832m.a
        public final void onRouteUnselected(C3832m c3832m, C3832m.g gVar) {
            DialogC9254i.this.m13067q(false);
        }

        @Override // p278N4.C3832m.a
        public final void onRouteVolumeChanged(C3832m c3832m, C3832m.g gVar) {
            DialogC9254i dialogC9254i = DialogC9254i.this;
            SeekBar seekBar = (SeekBar) dialogC9254i.f32734t0.get(gVar);
            int i10 = gVar.f13025p;
            int i11 = DialogC9254i.f32681R0;
            if (seekBar == null || dialogC9254i.f32729o0 == gVar) {
                return;
            }
            seekBar.setProgress(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.i$l */
    /* JADX INFO: compiled from: MusicApp */
    public class l implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a */
        public final a f32760a = new a();

        /* JADX INFO: renamed from: androidx.mediarouter.app.i$l$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                DialogC9254i dialogC9254i = DialogC9254i.this;
                if (dialogC9254i.f32729o0 != null) {
                    dialogC9254i.f32729o0 = null;
                    if (dialogC9254i.f32686E0) {
                        dialogC9254i.m13067q(dialogC9254i.f32687F0);
                    }
                }
            }
        }

        public l() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            if (z10) {
                C3832m.g gVar = (C3832m.g) seekBar.getTag();
                int i11 = DialogC9254i.f32681R0;
                gVar.m5907j(i10);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            DialogC9254i dialogC9254i = DialogC9254i.this;
            if (dialogC9254i.f32729o0 != null) {
                dialogC9254i.f32727m0.removeCallbacks(this.f32760a);
            }
            dialogC9254i.f32729o0 = (C3832m.g) seekBar.getTag();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            DialogC9254i.this.f32727m0.postDelayed(this.f32760a, 500L);
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.i$m */
    /* JADX INFO: compiled from: MusicApp */
    public class m extends ArrayAdapter<C3832m.g> {

        /* JADX INFO: renamed from: a */
        public final float f32763a;

        public m(Context context, ArrayList arrayList) {
            super(context, 0, arrayList);
            this.f32763a = C9264s.m13097c(context);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x00b7  */
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            DialogC9254i dialogC9254i = DialogC9254i.this;
            if (view == null) {
                view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mr_controller_volume_item, viewGroup, false);
            } else {
                DialogC9254i.m13058n((LinearLayout) view.findViewById(R.id.volume_item_container), dialogC9254i.f32731q0);
                View viewFindViewById = view.findViewById(R.id.mr_volume_item_icon);
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                int i11 = dialogC9254i.f32730p0;
                layoutParams.width = i11;
                layoutParams.height = i11;
                viewFindViewById.setLayoutParams(layoutParams);
            }
            C3832m.g item = getItem(i10);
            if (item != null) {
                boolean z10 = item.f13016g;
                TextView textView = (TextView) view.findViewById(R.id.mr_name);
                textView.setEnabled(z10);
                textView.setText(item.f13013d);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) view.findViewById(R.id.mr_volume_slider);
                Context context = viewGroup.getContext();
                OverlayListView overlayListView = dialogC9254i.f32717g0;
                int iM13096b = C9264s.m13096b(context);
                if (Color.alpha(iM13096b) != 255) {
                    iM13096b = C20727a.m27291g(iM13096b, ((Integer) overlayListView.getTag()).intValue());
                }
                mediaRouteVolumeSlider.m13049a(iM13096b, iM13096b);
                mediaRouteVolumeSlider.setTag(item);
                dialogC9254i.f32734t0.put(item, mediaRouteVolumeSlider);
                mediaRouteVolumeSlider.m13050b(!z10);
                mediaRouteVolumeSlider.setEnabled(z10);
                if (z10) {
                    if (dialogC9254i.f32710a0) {
                        if (((!item.m5902e() || C3832m.m5884h()) ? item.f13024o : 0) == 1) {
                            mediaRouteVolumeSlider.setMax(item.f13026q);
                            mediaRouteVolumeSlider.setProgress(item.f13025p);
                            mediaRouteVolumeSlider.setOnSeekBarChangeListener(dialogC9254i.f32728n0);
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
                ((ImageView) view.findViewById(R.id.mr_volume_item_icon)).setAlpha(z10 ? 255 : (int) (this.f32763a * 255.0f));
                ((LinearLayout) view.findViewById(R.id.volume_item_container)).setVisibility(dialogC9254i.f32726l0.contains(item) ? 4 : 0);
                HashSet hashSet = dialogC9254i.f32722j0;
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
        f32681R0 = (int) TimeUnit.SECONDS.toMillis(30L);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DialogC9254i(Context context, int i10) {
        ContextThemeWrapper contextThemeWrapperM13095a = C9264s.m13095a(i10, context, true);
        int iM13101g = C9264s.m13101g(contextThemeWrapperM13095a, R.attr.mediaRouteTheme);
        super(contextThemeWrapperM13095a, iM13101g == 0 ? C9264s.m13099e(contextThemeWrapperM13095a) : iM13101g);
        this.f32710a0 = true;
        this.f32702Q0 = new a();
        Context context2 = getContext();
        this.f32723k = context2;
        this.f32736v0 = new j();
        this.f32716g = C3832m.m5880d(context2);
        this.f32711b0 = C3832m.m5884h();
        this.f32718h = new k();
        this.f32721j = C3832m.m5883g();
        m13066o(C3832m.m5881e());
        this.f32733s0 = context2.getResources().getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_padding_top);
        this.f32700P0 = (AccessibilityManager) context2.getSystemService("accessibility");
        this.f32698N0 = AnimationUtils.loadInterpolator(contextThemeWrapperM13095a, R.interpolator.mr_linear_out_slow_in);
        this.f32699O0 = AnimationUtils.loadInterpolator(contextThemeWrapperM13095a, R.interpolator.mr_fast_out_slow_in);
    }

    /* JADX INFO: renamed from: n */
    public static void m13058n(View view, int i10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i10;
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: f */
    public final void m13059f(View view, int i10) {
        g gVar = new g(view, view.getLayoutParams().height, i10);
        gVar.setDuration(this.f32692J0);
        gVar.setInterpolator(this.f32697M0);
        view.startAnimation(gVar);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m13060h() {
        return (this.f32739x0 == null && this.f32737w0 == null) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public final void m13061i(boolean z10) {
        HashSet hashSet;
        int firstVisiblePosition = this.f32717g0.getFirstVisiblePosition();
        for (int i10 = 0; i10 < this.f32717g0.getChildCount(); i10++) {
            View childAt = this.f32717g0.getChildAt(i10);
            C3832m.g item = this.f32719h0.getItem(firstVisiblePosition + i10);
            if (!z10 || (hashSet = this.f32722j0) == null || !hashSet.contains(item)) {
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
        for (OverlayListView.C9245a c9245a : this.f32717g0.f32626a) {
            c9245a.f32636j = true;
            c9245a.f32637k = true;
            C9251f c9251f = c9245a.f32638l;
            if (c9251f != null) {
                DialogC9254i dialogC9254i = c9251f.f32678b;
                dialogC9254i.f32726l0.remove(c9251f.f32677a);
                dialogC9254i.f32719h0.notifyDataSetChanged();
            }
        }
        if (z10) {
            return;
        }
        m13062j(false);
    }

    /* JADX INFO: renamed from: j */
    public final void m13062j(boolean z10) {
        this.f32722j0 = null;
        this.f32724k0 = null;
        this.f32690H0 = false;
        if (this.f32691I0) {
            this.f32691I0 = false;
            m13070t(z10);
        }
        this.f32717g0.setEnabled(true);
    }

    /* JADX INFO: renamed from: k */
    public final int m13063k(int i10, int i11) {
        float f10;
        float f11;
        if (i10 >= i11) {
            f10 = this.f32740y * i11;
            f11 = i10;
        } else {
            f10 = this.f32740y * 9.0f;
            f11 = 16.0f;
        }
        return (int) ((f10 / f11) + 0.5f);
    }

    /* JADX INFO: renamed from: l */
    public final int m13064l(boolean z10) {
        if (!z10 && this.f32714e0.getVisibility() != 0) {
            return 0;
        }
        int paddingBottom = this.f32712c0.getPaddingBottom() + this.f32712c0.getPaddingTop();
        if (z10) {
            paddingBottom += this.f32713d0.getMeasuredHeight();
        }
        if (this.f32714e0.getVisibility() == 0) {
            paddingBottom += this.f32714e0.getMeasuredHeight();
        }
        return (z10 && this.f32714e0.getVisibility() == 0) ? this.f32715f0.getMeasuredHeight() + paddingBottom : paddingBottom;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m13065m() {
        C3832m.g gVar = this.f32721j;
        return gVar.m5902e() && Collections.unmodifiableList(gVar.f13031v).size() > 1;
    }

    /* JADX INFO: renamed from: o */
    public final void m13066o(MediaSessionCompat.Token token) {
        MediaControllerCompat mediaControllerCompat = this.f32735u0;
        j jVar = this.f32736v0;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.m11090e(jVar);
            this.f32735u0 = null;
        }
        if (token != null && this.f32738x) {
            MediaControllerCompat mediaControllerCompat2 = new MediaControllerCompat(this.f32723k, token);
            this.f32735u0 = mediaControllerCompat2;
            mediaControllerCompat2.m11089d(jVar, null);
            MediaMetadataCompat mediaMetadataCompatM11087b = this.f32735u0.m11087b();
            this.f32739x0 = mediaMetadataCompatM11087b != null ? mediaMetadataCompatM11087b.m11073a() : null;
            this.f32737w0 = this.f32735u0.m11088c();
            m13068r();
            m13067q(false);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f32738x = true;
        this.f32716g.m5889a(C3831l.f12980c, this.f32718h, 2);
        m13066o(C3832m.m5881e());
    }

    @Override // androidx.appcompat.app.DialogInterfaceC8598d, p722k.DialogC19623r, p609e.DialogC18202m, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        setContentView(R.layout.mr_controller_material_dialog_b);
        findViewById(android.R.id.button3).setVisibility(8);
        h hVar = new h();
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.mr_expandable_area);
        this.f32703T = frameLayout;
        frameLayout.setOnClickListener(new b());
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mr_dialog_area);
        this.f32704U = linearLayout;
        linearLayout.setOnClickListener(new c());
        Context context = this.f32723k;
        int iM13100f = C9264s.m13100f(context, R.attr.colorPrimary);
        if (C20727a.m27288d(iM13100f, C9264s.m13100f(context, android.R.attr.colorBackground)) < 3.0d) {
            iM13100f = C9264s.m13100f(context, R.attr.colorAccent);
        }
        Button button = (Button) findViewById(android.R.id.button2);
        this.f32689H = button;
        button.setText(R.string.mr_controller_disconnect);
        this.f32689H.setTextColor(iM13100f);
        this.f32689H.setOnClickListener(hVar);
        Button button2 = (Button) findViewById(android.R.id.button1);
        this.f32694L = button2;
        button2.setText(R.string.mr_controller_stop_casting);
        this.f32694L.setTextColor(iM13100f);
        this.f32694L.setOnClickListener(hVar);
        this.f32709Z = (TextView) findViewById(R.id.mr_name);
        ((ImageButton) findViewById(R.id.mr_close)).setOnClickListener(hVar);
        this.f32705V = (FrameLayout) findViewById(R.id.mr_default_control);
        d dVar = new d();
        ImageView imageView = (ImageView) findViewById(R.id.mr_art);
        this.f32706W = imageView;
        imageView.setOnClickListener(dVar);
        findViewById(R.id.mr_control_title_container).setOnClickListener(dVar);
        this.f32712c0 = (LinearLayout) findViewById(R.id.mr_media_main_control);
        this.f32715f0 = findViewById(R.id.mr_control_divider);
        this.f32713d0 = (RelativeLayout) findViewById(R.id.mr_playback_control);
        this.f32707X = (TextView) findViewById(R.id.mr_control_title);
        this.f32708Y = (TextView) findViewById(R.id.mr_control_subtitle);
        ImageButton imageButton = (ImageButton) findViewById(R.id.mr_control_playback_ctrl);
        this.f32696M = imageButton;
        imageButton.setOnClickListener(hVar);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.mr_volume_control);
        this.f32714e0 = linearLayout2;
        linearLayout2.setVisibility(8);
        SeekBar seekBar = (SeekBar) findViewById(R.id.mr_volume_slider);
        this.f32727m0 = seekBar;
        C3832m.g gVar = this.f32721j;
        seekBar.setTag(gVar);
        l lVar = new l();
        this.f32728n0 = lVar;
        this.f32727m0.setOnSeekBarChangeListener(lVar);
        this.f32717g0 = (OverlayListView) findViewById(R.id.mr_volume_group_list);
        this.f32720i0 = new ArrayList();
        m mVar = new m(this.f32717g0.getContext(), this.f32720i0);
        this.f32719h0 = mVar;
        this.f32717g0.setAdapter((ListAdapter) mVar);
        this.f32726l0 = new HashSet();
        LinearLayout linearLayout3 = this.f32712c0;
        OverlayListView overlayListView = this.f32717g0;
        boolean zM13065m = m13065m();
        int iM13100f2 = C9264s.m13100f(context, R.attr.colorPrimary);
        int iM13100f3 = C9264s.m13100f(context, R.attr.colorPrimaryDark);
        if (zM13065m && C9264s.m13096b(context) == -570425344) {
            iM13100f3 = iM13100f2;
            iM13100f2 = -1;
        }
        linearLayout3.setBackgroundColor(iM13100f2);
        overlayListView.setBackgroundColor(iM13100f3);
        linearLayout3.setTag(Integer.valueOf(iM13100f2));
        overlayListView.setTag(Integer.valueOf(iM13100f3));
        MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) this.f32727m0;
        LinearLayout linearLayout4 = this.f32712c0;
        int iM13096b = C9264s.m13096b(context);
        if (Color.alpha(iM13096b) != 255) {
            iM13096b = C20727a.m27291g(iM13096b, ((Integer) linearLayout4.getTag()).intValue());
        }
        mediaRouteVolumeSlider.m13049a(iM13096b, iM13096b);
        HashMap map = new HashMap();
        this.f32734t0 = map;
        map.put(gVar, this.f32727m0);
        MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) findViewById(R.id.mr_group_expand_collapse);
        this.f32701Q = mediaRouteExpandCollapseButton;
        mediaRouteExpandCollapseButton.f32619j = new e();
        this.f32697M0 = this.f32688G0 ? this.f32698N0 : this.f32699O0;
        this.f32692J0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_animation_duration_ms);
        this.f32693K0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_fade_in_duration_ms);
        this.f32695L0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_fade_out_duration_ms);
        this.f32725l = true;
        m13069s();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f32716g.m5890j(this.f32718h);
        m13066o(null);
        this.f32738x = false;
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.app.DialogInterfaceC8598d, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 25 && i10 != 24) {
            return super.onKeyDown(i10, keyEvent);
        }
        if (this.f32711b0 || !this.f32688G0) {
            this.f32721j.m5908k(i10 == 25 ? -1 : 1);
        }
        return true;
    }

    @Override // androidx.appcompat.app.DialogInterfaceC8598d, android.app.Dialog, android.view.KeyEvent.Callback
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
    /* JADX INFO: renamed from: q */
    public final void m13067q(boolean z10) {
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
        if (this.f32729o0 != null) {
            this.f32686E0 = true;
            this.f32687F0 = z10 | this.f32687F0;
            return;
        }
        this.f32686E0 = false;
        this.f32687F0 = false;
        C3832m.g gVar = this.f32721j;
        if (!gVar.m5904g() || gVar.m5901d()) {
            dismiss();
            return;
        }
        if (this.f32725l) {
            this.f32709Z.setText(gVar.f13013d);
            this.f32689H.setVisibility(gVar.f13019j ? 0 : 8);
            if (this.f32683B0) {
                Bitmap bitmap = this.f32684C0;
                if (bitmap == null || !bitmap.isRecycled()) {
                    this.f32706W.setImageBitmap(this.f32684C0);
                    this.f32706W.setBackgroundColor(this.f32685D0);
                } else {
                    Objects.toString(this.f32684C0);
                }
                this.f32683B0 = false;
                this.f32684C0 = null;
                this.f32685D0 = 0;
            }
            boolean z15 = this.f32711b0;
            if (!z15 && m13065m()) {
                this.f32714e0.setVisibility(8);
                this.f32688G0 = true;
                this.f32717g0.setVisibility(0);
                this.f32697M0 = this.f32688G0 ? this.f32698N0 : this.f32699O0;
                m13070t(false);
            } else if ((!this.f32688G0 || z15) && this.f32710a0) {
                if (((!gVar.m5902e() || C3832m.m5884h()) ? gVar.f13024o : 0) != 1) {
                    this.f32714e0.setVisibility(8);
                } else if (this.f32714e0.getVisibility() == 8) {
                    this.f32714e0.setVisibility(0);
                    this.f32727m0.setMax(gVar.f13026q);
                    this.f32727m0.setProgress(gVar.f13025p);
                    this.f32701Q.setVisibility(m13065m() ? 0 : 8);
                }
            } else {
                this.f32714e0.setVisibility(8);
            }
            if (m13060h()) {
                MediaDescriptionCompat mediaDescriptionCompat = this.f32739x0;
                CharSequence charSequence = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f29603b;
                boolean zIsEmpty = TextUtils.isEmpty(charSequence);
                MediaDescriptionCompat mediaDescriptionCompat2 = this.f32739x0;
                CharSequence charSequence2 = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.f29604c : null;
                boolean zIsEmpty2 = TextUtils.isEmpty(charSequence2);
                if (gVar.f13027r != -1) {
                    this.f32707X.setText(R.string.mr_controller_casting_screen);
                } else {
                    PlaybackStateCompat playbackStateCompat2 = this.f32737w0;
                    if (playbackStateCompat2 == null || playbackStateCompat2.f29667a == 0) {
                        this.f32707X.setText(R.string.mr_controller_no_media_selected);
                    } else {
                        if (zIsEmpty && zIsEmpty2) {
                            this.f32707X.setText(R.string.mr_controller_no_info_available);
                        } else {
                            if (zIsEmpty) {
                                z11 = false;
                            } else {
                                this.f32707X.setText(charSequence);
                                z11 = true;
                            }
                            if (zIsEmpty2) {
                                z12 = false;
                            } else {
                                this.f32708Y.setText(charSequence2);
                                z12 = true;
                            }
                        }
                        TextView textView = this.f32707X;
                        if (z11) {
                            i10 = 0;
                        } else {
                            i10 = 8;
                        }
                        textView.setVisibility(i10);
                        TextView textView2 = this.f32708Y;
                        if (z12) {
                            i11 = 0;
                        } else {
                            i11 = 8;
                        }
                        textView2.setVisibility(i11);
                        playbackStateCompat = this.f32737w0;
                        if (playbackStateCompat != null) {
                            i12 = playbackStateCompat.f29667a;
                            if (i12 != 6 || i12 == 3) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            context = this.f32696M.getContext();
                            if (!z13 && (this.f32737w0.f29671e & 514) != 0) {
                                i13 = R.attr.mediaRoutePauseDrawable;
                                i14 = R.string.mr_controller_pause;
                            } else if (!z13 && (this.f32737w0.f29671e & 1) != 0) {
                                i13 = R.attr.mediaRouteStopDrawable;
                                i14 = R.string.mr_controller_stop;
                            } else if (!z13 || (this.f32737w0.f29671e & 516) == 0) {
                                z14 = false;
                                i13 = 0;
                                i14 = 0;
                            } else {
                                i13 = R.attr.mediaRoutePlayDrawable;
                                i14 = R.string.mr_controller_play;
                            }
                            this.f32696M.setVisibility(z14 ? 0 : 8);
                            if (z14) {
                                this.f32696M.setImageResource(C9264s.m13101g(context, i13));
                                this.f32696M.setContentDescription(context.getResources().getText(i14));
                            }
                        }
                    }
                }
                z12 = false;
                z11 = true;
                TextView textView3 = this.f32707X;
                if (z11) {
                    i10 = 0;
                } else {
                    i10 = 8;
                }
                textView3.setVisibility(i10);
                TextView textView4 = this.f32708Y;
                if (z12) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                textView4.setVisibility(i11);
                playbackStateCompat = this.f32737w0;
                if (playbackStateCompat != null) {
                    i12 = playbackStateCompat.f29667a;
                    if (i12 != 6) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    context = this.f32696M.getContext();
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
                    this.f32696M.setVisibility(z14 ? 0 : 8);
                    if (z14) {
                        this.f32696M.setImageResource(C9264s.m13101g(context, i13));
                        this.f32696M.setContentDescription(context.getResources().getText(i14));
                    }
                }
            }
            m13070t(z10);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m13068r() {
        MediaDescriptionCompat mediaDescriptionCompat = this.f32739x0;
        Bitmap bitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f29606e;
        Uri uri = mediaDescriptionCompat != null ? mediaDescriptionCompat.f29607f : null;
        i iVar = this.f32741y0;
        Bitmap bitmap2 = iVar == null ? this.f32742z0 : iVar.f32753a;
        Uri uri2 = iVar == null ? this.f32682A0 : iVar.f32754b;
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
        if (!m13065m() || this.f32711b0) {
            i iVar2 = this.f32741y0;
            if (iVar2 != null) {
                iVar2.cancel(true);
            }
            i iVar3 = new i();
            this.f32741y0 = iVar3;
            iVar3.execute(new Void[0]);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m13069s() {
        Context context = this.f32723k;
        int iM13073a = C9259n.m13073a(context);
        getWindow().setLayout(iM13073a, -2);
        View decorView = getWindow().getDecorView();
        this.f32740y = (iM13073a - decorView.getPaddingLeft()) - decorView.getPaddingRight();
        Resources resources = context.getResources();
        this.f32730p0 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_item_icon_size);
        this.f32731q0 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_item_height);
        this.f32732r0 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_max_height);
        this.f32742z0 = null;
        this.f32682A0 = null;
        m13068r();
        m13067q(false);
    }

    /* JADX INFO: renamed from: t */
    public final void m13070t(boolean z10) {
        this.f32705V.requestLayout();
        this.f32705V.getViewTreeObserver().addOnGlobalLayoutListener(new f(z10));
    }

    /* JADX INFO: renamed from: u */
    public final void m13071u(boolean z10) {
        int i10 = 0;
        this.f32715f0.setVisibility((this.f32714e0.getVisibility() == 0 && z10) ? 0 : 8);
        LinearLayout linearLayout = this.f32712c0;
        if (this.f32714e0.getVisibility() == 8 && !z10) {
            i10 = 8;
        }
        linearLayout.setVisibility(i10);
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }
}
