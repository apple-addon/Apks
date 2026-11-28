package androidx.mediarouter.app;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q extends p212k.r {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final /* synthetic */ int f32313v0 = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Context f32314H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f32315L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f32316M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f32317Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final a f32318T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public RecyclerView f32319U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public h f32320V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public j f32321W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public HashMap f32322X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public N4.m.g f32323Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public HashMap f32324Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f32325a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f32326b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f32327c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public ImageButton f32328d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Button f32329e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N4.m f32330f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ImageView f32331f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f32332g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public View f32333g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public N4.l f32334h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public ImageView f32335h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public TextView f32336i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public N4.m.g f32337j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public TextView f32338j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f32339k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public String f32340k0;
    public final ArrayList l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public MediaControllerCompat f32341l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final e f32342m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public MediaDescriptionCompat f32343n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public d f32344o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Bitmap f32345p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public Uri f32346q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f32347r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public Bitmap f32348s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f32349t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final boolean f32350u0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayList f32351x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList f32352y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            q qVar = q.this;
            if (i10 == 1) {
                qVar.m();
            } else if (i10 == 2 && qVar.f32323Y != null) {
                qVar.f32323Y = null;
                qVar.n();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            q.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            q qVar = q.this;
            if (qVar.f32337j.g()) {
                qVar.f32330f.getClass();
                N4.m.m(2);
            }
            qVar.dismiss();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends AsyncTask<Void, Void, Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bitmap f32356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uri f32357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32358c;

        public d() {
            MediaDescriptionCompat mediaDescriptionCompat = q.this.f32343n0;
            Bitmap bitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f29190e;
            if (bitmap != null && bitmap.isRecycled()) {
                bitmap = null;
            }
            this.f32356a = bitmap;
            MediaDescriptionCompat mediaDescriptionCompat2 = q.this.f32343n0;
            this.f32357b = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.f29191f : null;
        }

        public final BufferedInputStream a(Uri uri) throws IOException {
            InputStream inputStreamOpenInputStream;
            String lowerCase = uri.getScheme().toLowerCase();
            if ("android.resource".equals(lowerCase) || GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equals(lowerCase) || "file".equals(lowerCase)) {
                inputStreamOpenInputStream = q.this.f32314H.getContentResolver().openInputStream(uri);
            } else {
                URLConnection uRLConnectionOpenConnection = new URL(uri.toString()).openConnection();
                uRLConnectionOpenConnection.setConnectTimeout(30000);
                uRLConnectionOpenConnection.setReadTimeout(30000);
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
            Bitmap bitmapDecodeStream = this.f32356a;
            if (bitmapDecodeStream == null) {
                Uri uri = this.f32357b;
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
                                            options.inSampleSize = Math.max(1, Integer.highestOneBit(options.outHeight / q.this.f32314H.getResources().getDimensionPixelSize(R.dimen.mr_cast_meta_art_size)));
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
                this.f32358c = Collections.unmodifiableList(arrayList).isEmpty() ? 0 : ((V4.b.d) Collections.unmodifiableList(arrayList).get(0)).f23484d;
            }
            return bitmapDecodeStream;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            q qVar = q.this;
            qVar.f32344o0 = null;
            Bitmap bitmap3 = qVar.f32345p0;
            Bitmap bitmap4 = this.f32356a;
            boolean zEquals = Objects.equals(bitmap3, bitmap4);
            Uri uri = this.f32357b;
            if (zEquals && Objects.equals(qVar.f32346q0, uri)) {
                return;
            }
            qVar.f32345p0 = bitmap4;
            qVar.f32348s0 = bitmap2;
            qVar.f32346q0 = uri;
            qVar.f32349t0 = this.f32358c;
            qVar.f32347r0 = true;
            qVar.k();
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            q qVar = q.this;
            qVar.f32347r0 = false;
            qVar.f32348s0 = null;
            qVar.f32349t0 = 0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e extends MediaControllerCompat.a {
        public e() {
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public final void a(MediaMetadataCompat mediaMetadataCompat) {
            MediaDescriptionCompat mediaDescriptionCompatA = mediaMetadataCompat == null ? null : mediaMetadataCompat.a();
            q qVar = q.this;
            qVar.f32343n0 = mediaDescriptionCompatA;
            qVar.f();
            qVar.k();
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public final void c() {
            q qVar = q.this;
            MediaControllerCompat mediaControllerCompat = qVar.f32341l0;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.e(qVar.f32342m0);
                qVar.f32341l0 = null;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public abstract class f extends RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public N4.m.g f32361u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final ImageButton f32362v;
        public final MediaRouteVolumeSlider w;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int iMax;
                f fVar = f.this;
                q qVar = q.this;
                if (qVar.f32323Y != null) {
                    qVar.f32318T.removeMessages(2);
                }
                q qVar2 = q.this;
                qVar2.f32323Y = fVar.f32361u;
                boolean zIsActivated = view.isActivated();
                boolean z10 = !zIsActivated;
                if (zIsActivated) {
                    Integer num = (Integer) qVar2.f32324Z.get(fVar.f32361u.f12853c);
                    iMax = num == null ? 1 : Math.max(1, num.intValue());
                } else {
                    iMax = 0;
                }
                fVar.t(z10);
                fVar.w.setProgress(iMax);
                fVar.f32361u.j(iMax);
                qVar2.f32318T.sendEmptyMessageDelayed(2, 500L);
            }
        }

        public f(View view, ImageButton imageButton, MediaRouteVolumeSlider mediaRouteVolumeSlider) {
            int color;
            int color2;
            super(view);
            this.f32362v = imageButton;
            this.w = mediaRouteVolumeSlider;
            Context context = q.this.f32314H;
            Drawable drawableF = Bj.a.f(context, R.drawable.mr_cast_mute_button);
            if (s.h(context)) {
                drawableF.setTint(context.getColor(R.color.mr_dynamic_dialog_icon_light));
            }
            imageButton.setImageDrawable(drawableF);
            Context context2 = q.this.f32314H;
            if (s.h(context2)) {
                color = context2.getColor(R.color.mr_cast_progressbar_progress_and_thumb_light);
                color2 = context2.getColor(R.color.mr_cast_progressbar_background_light);
            } else {
                color = context2.getColor(R.color.mr_cast_progressbar_progress_and_thumb_dark);
                color2 = context2.getColor(R.color.mr_cast_progressbar_background_dark);
            }
            mediaRouteVolumeSlider.a(color, color2);
        }

        public final void s(N4.m.g gVar) {
            this.f32361u = gVar;
            int i10 = gVar.f12865p;
            boolean z10 = i10 == 0;
            ImageButton imageButton = this.f32362v;
            imageButton.setActivated(z10);
            imageButton.setOnClickListener(new a());
            N4.m.g gVar2 = this.f32361u;
            MediaRouteVolumeSlider mediaRouteVolumeSlider = this.w;
            mediaRouteVolumeSlider.setTag(gVar2);
            mediaRouteVolumeSlider.setMax(gVar.f12866q);
            mediaRouteVolumeSlider.setProgress(i10);
            mediaRouteVolumeSlider.setOnSeekBarChangeListener(q.this.f32321W);
        }

        public final void t(boolean z10) {
            ImageButton imageButton = this.f32362v;
            if (imageButton.isActivated() == z10) {
                return;
            }
            imageButton.setActivated(z10);
            q qVar = q.this;
            if (z10) {
                qVar.f32324Z.put(this.f32361u.f12853c, Integer.valueOf(this.w.getProgress()));
            } else {
                qVar.f32324Z.remove(this.f32361u.f12853c);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class g extends N4.m.a {
        public g() {
        }

        @Override // N4.m.a
        public final void onRouteAdded(N4.m mVar, N4.m.g gVar) {
            q.this.m();
        }

        @Override // N4.m.a
        public final void onRouteChanged(N4.m mVar, N4.m.g gVar) {
            N4.m.d dVarA;
            q qVar = q.this;
            if (gVar == qVar.f32337j) {
                gVar.getClass();
                if (N4.m.g.b() != null) {
                    N4.m.f fVar = gVar.f12851a;
                    fVar.getClass();
                    N4.m.b();
                    for (N4.m.g gVar2 : Collections.unmodifiableList(fVar.f12847b)) {
                        if (!Collections.unmodifiableList(qVar.f32337j.f12871v).contains(gVar2) && (dVarA = qVar.f32337j.a()) != null && dVarA.o(gVar2) && !qVar.l.contains(gVar2)) {
                            qVar.n();
                            qVar.l();
                            return;
                        }
                    }
                }
            }
            qVar.m();
        }

        @Override // N4.m.a
        public final void onRouteRemoved(N4.m mVar, N4.m.g gVar) {
            q.this.m();
        }

        @Override // N4.m.a
        public final void onRouteSelected(N4.m mVar, N4.m.g gVar) {
            q qVar = q.this;
            qVar.f32337j = gVar;
            qVar.n();
            qVar.l();
        }

        @Override // N4.m.a
        public final void onRouteUnselected(N4.m mVar, N4.m.g gVar) {
            q.this.m();
        }

        @Override // N4.m.a
        public final void onRouteVolumeChanged(N4.m mVar, N4.m.g gVar) {
            f fVar;
            int i10 = gVar.f12865p;
            int i11 = q.f32313v0;
            q qVar = q.this;
            if (qVar.f32323Y == gVar || (fVar = (f) qVar.f32322X.get(gVar.f12853c)) == null) {
                return;
            }
            int i12 = fVar.f32361u.f12865p;
            fVar.t(i12 == 0);
            fVar.w.setProgress(i12);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements Comparator<N4.m.g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f32402a = new i();

        @Override // java.util.Comparator
        public final int compare(N4.m.g gVar, N4.m.g gVar2) {
            return gVar.f12854d.compareToIgnoreCase(gVar2.f12854d);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class j implements SeekBar.OnSeekBarChangeListener {
        public j() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            if (z10) {
                N4.m.g gVar = (N4.m.g) seekBar.getTag();
                f fVar = (f) q.this.f32322X.get(gVar.f12853c);
                if (fVar != null) {
                    fVar.t(i10 == 0);
                }
                gVar.j(i10);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            q qVar = q.this;
            if (qVar.f32323Y != null) {
                qVar.f32318T.removeMessages(2);
            }
            qVar.f32323Y = (N4.m.g) seekBar.getTag();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            q.this.f32318T.sendEmptyMessageDelayed(2, 500L);
        }
    }

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q(Context context) {
        ContextThemeWrapper contextThemeWrapperA = s.a(0, context, false);
        int iG = s.g(contextThemeWrapperA, R.attr.mediaRouteTheme);
        super(contextThemeWrapperA, iG == 0 ? s.e(contextThemeWrapperA) : iG);
        this.f32334h = N4.l.f12822c;
        this.f32339k = new ArrayList();
        this.l = new ArrayList();
        this.f32351x = new ArrayList();
        this.f32352y = new ArrayList();
        this.f32318T = new a();
        Context context2 = getContext();
        this.f32314H = context2;
        this.f32330f = N4.m.d(context2);
        this.f32350u0 = N4.m.h();
        this.f32332g = new g();
        this.f32337j = N4.m.g();
        this.f32342m0 = new e();
        h(N4.m.e());
    }

    public final void e(List<N4.m.g> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            N4.m.g gVar = list.get(size);
            if (gVar.d() || !gVar.f12857g || !gVar.h(this.f32334h) || this.f32337j == gVar) {
                list.remove(size);
            }
        }
    }

    public final void f() {
        MediaDescriptionCompat mediaDescriptionCompat = this.f32343n0;
        Bitmap bitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f29190e;
        Uri uri = mediaDescriptionCompat != null ? mediaDescriptionCompat.f29191f : null;
        d dVar = this.f32344o0;
        Bitmap bitmap2 = dVar == null ? this.f32345p0 : dVar.f32356a;
        Uri uri2 = dVar == null ? this.f32346q0 : dVar.f32357b;
        if (bitmap2 != bitmap || (bitmap2 == null && !Objects.equals(uri2, uri))) {
            d dVar2 = this.f32344o0;
            if (dVar2 != null) {
                dVar2.cancel(true);
            }
            d dVar3 = new d();
            this.f32344o0 = dVar3;
            dVar3.execute(new Void[0]);
        }
    }

    public final void h(MediaSessionCompat.Token token) {
        MediaControllerCompat mediaControllerCompat = this.f32341l0;
        e eVar = this.f32342m0;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.e(eVar);
            this.f32341l0 = null;
        }
        if (token != null && this.f32316M) {
            MediaControllerCompat mediaControllerCompat2 = new MediaControllerCompat(this.f32314H, token);
            this.f32341l0 = mediaControllerCompat2;
            mediaControllerCompat2.d(eVar, null);
            MediaMetadataCompat mediaMetadataCompatB = this.f32341l0.b();
            this.f32343n0 = mediaMetadataCompatB != null ? mediaMetadataCompatB.a() : null;
            f();
            k();
        }
    }

    public final void i(N4.l lVar) {
        if (lVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.f32334h.equals(lVar)) {
            return;
        }
        this.f32334h = lVar;
        if (this.f32316M) {
            N4.m mVar = this.f32330f;
            g gVar = this.f32332g;
            mVar.j(gVar);
            mVar.a(lVar, gVar, 1);
            l();
        }
    }

    public final void j() {
        Context context = this.f32314H;
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : n.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        this.f32345p0 = null;
        this.f32346q0 = null;
        f();
        k();
        m();
    }

    public final void k() {
        Bitmap bitmap;
        if ((this.f32323Y != null || this.f32325a0) ? true : !this.f32315L) {
            this.f32327c0 = true;
            return;
        }
        this.f32327c0 = false;
        if (!this.f32337j.g() || this.f32337j.d()) {
            dismiss();
        }
        if (!this.f32347r0 || (((bitmap = this.f32348s0) != null && bitmap.isRecycled()) || this.f32348s0 == null)) {
            Bitmap bitmap2 = this.f32348s0;
            if (bitmap2 != null && bitmap2.isRecycled()) {
                Objects.toString(this.f32348s0);
            }
            this.f32335h0.setVisibility(8);
            this.f32333g0.setVisibility(8);
            this.f32331f0.setImageBitmap(null);
        } else {
            this.f32335h0.setVisibility(0);
            this.f32335h0.setImageBitmap(this.f32348s0);
            this.f32335h0.setBackgroundColor(this.f32349t0);
            this.f32333g0.setVisibility(0);
            Bitmap bitmap3 = this.f32348s0;
            RenderScript renderScriptCreate = RenderScript.create(this.f32314H);
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap3);
            Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            scriptIntrinsicBlurCreate.setRadius(10.0f);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
            Bitmap bitmapCopy = bitmap3.copy(bitmap3.getConfig(), true);
            allocationCreateTyped.copyTo(bitmapCopy);
            allocationCreateFromBitmap.destroy();
            allocationCreateTyped.destroy();
            scriptIntrinsicBlurCreate.destroy();
            renderScriptCreate.destroy();
            this.f32331f0.setImageBitmap(bitmapCopy);
        }
        this.f32347r0 = false;
        this.f32348s0 = null;
        this.f32349t0 = 0;
        MediaDescriptionCompat mediaDescriptionCompat = this.f32343n0;
        CharSequence charSequence = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f29187b;
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        MediaDescriptionCompat mediaDescriptionCompat2 = this.f32343n0;
        CharSequence charSequence2 = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.f29188c : null;
        boolean zIsEmpty2 = TextUtils.isEmpty(charSequence2);
        if (zIsEmpty) {
            this.f32336i0.setText(this.f32340k0);
        } else {
            this.f32336i0.setText(charSequence);
        }
        if (zIsEmpty2) {
            this.f32338j0.setVisibility(8);
        } else {
            this.f32338j0.setText(charSequence2);
            this.f32338j0.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l() {
        ArrayList arrayList = this.f32339k;
        arrayList.clear();
        ArrayList arrayList2 = this.l;
        arrayList2.clear();
        ArrayList arrayList3 = this.f32351x;
        arrayList3.clear();
        arrayList.addAll(Collections.unmodifiableList(this.f32337j.f12871v));
        N4.m.d dVarA = this.f32337j.a();
        if (dVarA != null) {
            N4.m.f fVar = this.f32337j.f12851a;
            fVar.getClass();
            N4.m.b();
            for (N4.m.g gVar : Collections.unmodifiableList(fVar.f12847b)) {
                if (dVarA.o(gVar)) {
                    arrayList2.add(gVar);
                }
                N4.i.b.a aVar = (N4.i.b.a) dVarA.f12834x.get(gVar.f12853c);
                if (aVar != null && aVar.f12811e) {
                    arrayList3.add(gVar);
                }
            }
        }
        e(arrayList2);
        e(arrayList3);
        i iVar = i.f32402a;
        Collections.sort(arrayList, iVar);
        Collections.sort(arrayList2, iVar);
        Collections.sort(arrayList3, iVar);
        this.f32320V.z();
    }

    public final void m() {
        if (this.f32316M) {
            if (SystemClock.uptimeMillis() - this.f32317Q < 300) {
                a aVar = this.f32318T;
                aVar.removeMessages(1);
                aVar.sendEmptyMessageAtTime(1, this.f32317Q + 300);
                return;
            }
            if ((this.f32323Y != null || this.f32325a0) ? true : !this.f32315L) {
                this.f32326b0 = true;
                return;
            }
            this.f32326b0 = false;
            if (!this.f32337j.g() || this.f32337j.d()) {
                dismiss();
            }
            this.f32317Q = SystemClock.uptimeMillis();
            this.f32320V.y();
        }
    }

    public final void n() {
        if (this.f32326b0) {
            m();
        }
        if (this.f32327c0) {
            k();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f32316M = true;
        this.f32330f.a(this.f32334h, this.f32332g, 1);
        l();
        h(N4.m.e());
    }

    @Override // p212k.r, p089e.m, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_cast_dialog);
        Context context = this.f32314H;
        getWindow().getDecorView().setBackgroundColor(context.getColor(s.h(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        ImageButton imageButton = (ImageButton) findViewById(R.id.mr_cast_close_button);
        this.f32328d0 = imageButton;
        imageButton.setColorFilter(-1);
        this.f32328d0.setOnClickListener(new b());
        Button button = (Button) findViewById(R.id.mr_cast_stop_button);
        this.f32329e0 = button;
        button.setTextColor(-1);
        this.f32329e0.setOnClickListener(new c());
        this.f32320V = new h();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_cast_list);
        this.f32319U = recyclerView;
        recyclerView.setAdapter(this.f32320V);
        this.f32319U.setLayoutManager(new LinearLayoutManager(1));
        this.f32321W = new j();
        this.f32322X = new HashMap();
        this.f32324Z = new HashMap();
        this.f32331f0 = (ImageView) findViewById(R.id.mr_cast_meta_background);
        this.f32333g0 = findViewById(R.id.mr_cast_meta_black_scrim);
        this.f32335h0 = (ImageView) findViewById(R.id.mr_cast_meta_art);
        TextView textView = (TextView) findViewById(R.id.mr_cast_meta_title);
        this.f32336i0 = textView;
        textView.setTextColor(-1);
        TextView textView2 = (TextView) findViewById(R.id.mr_cast_meta_subtitle);
        this.f32338j0 = textView2;
        textView2.setTextColor(-1);
        this.f32340k0 = context.getResources().getString(R.string.mr_cast_dialog_title_view_placeholder);
        this.f32315L = true;
        j();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f32316M = false;
        this.f32330f.j(this.f32332g);
        this.f32318T.removeCallbacksAndMessages(null);
        h(null);
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class h extends RecyclerView.f<RecyclerView.D> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ArrayList<f> f32366d = new ArrayList<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final LayoutInflater f32367e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Drawable f32368f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Drawable f32369g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Drawable f32370h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Drawable f32371i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public f f32372j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f32373k;
        public final AccelerateDecelerateInterpolator l;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends Animation {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f32375a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f32376b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ View f32377c;

            public a(View view, int i10, int i11) {
                this.f32375a = i10;
                this.f32376b = i11;
                this.f32377c = view;
            }

            @Override // android.view.animation.Animation
            public final void applyTransformation(float f10, Transformation transformation) {
                int i10 = this.f32375a;
                int i11 = this.f32376b;
                int i12 = i11 + ((int) ((i10 - i11) * f10));
                int i13 = q.f32313v0;
                View view = this.f32377c;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = i12;
                view.setLayoutParams(layoutParams);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class c extends RecyclerView.D {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final View f32380u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final ImageView f32381v;
            public final ProgressBar w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public final TextView f32382x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public final float f32383y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            public N4.m.g f32384z;

            public c(View view) {
                super(view);
                this.f32380u = view;
                this.f32381v = (ImageView) view.findViewById(R.id.mr_cast_group_icon);
                ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_cast_group_progress_bar);
                this.w = progressBar;
                this.f32382x = (TextView) view.findViewById(R.id.mr_cast_group_name);
                this.f32383y = s.c(q.this.f32314H);
                s.i(q.this.f32314H, progressBar);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class d extends f {

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public final TextView f32386y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            public final int f32387z;

            public d(View view) {
                super(view, (ImageButton) view.findViewById(R.id.mr_cast_mute_button), (MediaRouteVolumeSlider) view.findViewById(R.id.mr_cast_volume_slider));
                this.f32386y = (TextView) view.findViewById(R.id.mr_group_volume_route_name);
                Resources resources = q.this.f32314H.getResources();
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                TypedValue typedValue = new TypedValue();
                resources.getValue(R.dimen.mr_dynamic_volume_group_list_item_height, typedValue, true);
                this.f32387z = (int) typedValue.getDimension(displayMetrics);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class e extends RecyclerView.D {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final TextView f32388u;

            public e(View view) {
                super(view);
                this.f32388u = (TextView) view.findViewById(R.id.mr_cast_header_name);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Object f32389a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f32390b;

            public f(Object obj, int i10) {
                this.f32389a = obj;
                this.f32390b = i10;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class g extends f {

            /* JADX INFO: renamed from: A, reason: collision with root package name */
            public final ProgressBar f32391A;

            /* JADX INFO: renamed from: B, reason: collision with root package name */
            public final TextView f32392B;

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            public final RelativeLayout f32393C;

            /* JADX INFO: renamed from: D, reason: collision with root package name */
            public final CheckBox f32394D;

            /* JADX INFO: renamed from: E, reason: collision with root package name */
            public final float f32395E;

            /* JADX INFO: renamed from: F, reason: collision with root package name */
            public final int f32396F;

            /* JADX INFO: renamed from: G, reason: collision with root package name */
            public final a f32397G;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public final View f32399y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            public final ImageView f32400z;

            /* JADX INFO: compiled from: MusicApp */
            public class a implements View.OnClickListener {
                public a() {
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g gVar = g.this;
                    boolean zU = gVar.u(gVar.f32361u);
                    boolean z10 = !zU;
                    boolean zE = gVar.f32361u.e();
                    h hVar = h.this;
                    if (zU) {
                        q qVar = q.this;
                        N4.m.g gVar2 = gVar.f32361u;
                        qVar.f32330f.getClass();
                        if (gVar2 == null) {
                            throw new NullPointerException("route must not be null");
                        }
                        N4.m.b();
                        N4.a aVarC = N4.m.c();
                        N4.m.d dVarA = aVarC.f12720d.a();
                        if (dVarA != null) {
                            N4.i.b.a aVar = (N4.i.b.a) dVarA.f12834x.get(gVar2.f12853c);
                            if (aVar == null || !aVar.f12809c || !Collections.unmodifiableList(dVarA.f12871v).contains(gVar2)) {
                                gVar2.toString();
                            } else if (Collections.unmodifiableList(dVarA.f12871v).size() > 1) {
                                if (dVarA.g()) {
                                    N4.i.e eVar = aVarC.f12721e;
                                    if (!(eVar instanceof N4.i.b)) {
                                        throw new IllegalStateException("There is no currently selected dynamic group route.");
                                    }
                                    ((N4.i.b) eVar).n(gVar2.f12852b);
                                } else {
                                    if (dVarA.n() && aVarC.f(dVarA) != null) {
                                        throw null;
                                    }
                                    dVarA.toString();
                                }
                            }
                        }
                    } else {
                        q qVar2 = q.this;
                        N4.m.g gVar3 = gVar.f32361u;
                        qVar2.f32330f.getClass();
                        if (gVar3 == null) {
                            throw new NullPointerException("route must not be null");
                        }
                        N4.m.b();
                        N4.a aVarC2 = N4.m.c();
                        N4.m.d dVarA2 = aVarC2.f12720d.a();
                        if (dVarA2 != null) {
                            if (!dVarA2.o(gVar3) || Collections.unmodifiableList(dVarA2.f12871v).contains(gVar3)) {
                                gVar3.toString();
                            } else if (dVarA2.g()) {
                                N4.i.e eVar2 = aVarC2.f12721e;
                                if (!(eVar2 instanceof N4.i.b)) {
                                    throw new IllegalStateException("There is no currently selected dynamic group route.");
                                }
                                ((N4.i.b) eVar2).m(gVar3.f12852b);
                            } else {
                                if (dVarA2.n() && aVarC2.f(dVarA2) != null) {
                                    throw null;
                                }
                                dVarA2.toString();
                            }
                        }
                    }
                    gVar.v(z10, !zE);
                    if (zE) {
                        List listUnmodifiableList = Collections.unmodifiableList(q.this.f32337j.f12871v);
                        for (N4.m.g gVar4 : Collections.unmodifiableList(gVar.f32361u.f12871v)) {
                            if (listUnmodifiableList.contains(gVar4) != z10) {
                                f fVar = (f) q.this.f32322X.get(gVar4.f12853c);
                                if (fVar instanceof g) {
                                    ((g) fVar).v(z10, true);
                                }
                            }
                        }
                    }
                    N4.m.g gVar5 = gVar.f32361u;
                    q qVar3 = q.this;
                    List listUnmodifiableList2 = Collections.unmodifiableList(qVar3.f32337j.f12871v);
                    int iMax = Math.max(1, listUnmodifiableList2.size());
                    if (gVar5.e()) {
                        Iterator it = Collections.unmodifiableList(gVar5.f12871v).iterator();
                        while (it.hasNext()) {
                            if (listUnmodifiableList2.contains((N4.m.g) it.next()) != z10) {
                                iMax += !zU ? 1 : -1;
                            }
                        }
                    } else {
                        iMax += zU ? -1 : 1;
                    }
                    q qVar4 = q.this;
                    boolean z11 = qVar4.f32350u0 && Collections.unmodifiableList(qVar4.f32337j.f12871v).size() > 1;
                    boolean z12 = qVar3.f32350u0 && iMax >= 2;
                    if (z11 != z12) {
                        RecyclerView.D dJ = qVar3.f32319U.J(0);
                        if (dJ instanceof d) {
                            d dVar = (d) dJ;
                            hVar.w(dVar.f33215a, z12 ? dVar.f32387z : 0);
                        }
                    }
                }
            }

            public g(View view) {
                super(view, (ImageButton) view.findViewById(R.id.mr_cast_mute_button), (MediaRouteVolumeSlider) view.findViewById(R.id.mr_cast_volume_slider));
                this.f32397G = new a();
                this.f32399y = view;
                this.f32400z = (ImageView) view.findViewById(R.id.mr_cast_route_icon);
                ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_cast_route_progress_bar);
                this.f32391A = progressBar;
                this.f32392B = (TextView) view.findViewById(R.id.mr_cast_route_name);
                this.f32393C = (RelativeLayout) view.findViewById(R.id.mr_cast_volume_layout);
                CheckBox checkBox = (CheckBox) view.findViewById(R.id.mr_cast_checkbox);
                this.f32394D = checkBox;
                q qVar = q.this;
                Context context = qVar.f32314H;
                Drawable drawableF = Bj.a.f(context, R.drawable.mr_cast_checkbox);
                if (s.h(context)) {
                    drawableF.setTint(context.getColor(R.color.mr_dynamic_dialog_icon_light));
                }
                checkBox.setButtonDrawable(drawableF);
                s.i(qVar.f32314H, progressBar);
                this.f32395E = s.c(qVar.f32314H);
                Resources resources = qVar.f32314H.getResources();
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                TypedValue typedValue = new TypedValue();
                resources.getValue(R.dimen.mr_dynamic_dialog_row_height, typedValue, true);
                this.f32396F = (int) typedValue.getDimension(displayMetrics);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final boolean u(N4.m.g gVar) {
                if (gVar.g()) {
                    return true;
                }
                N4.m.d dVarA = q.this.f32337j.a();
                if (dVarA == null) {
                    return false;
                }
                N4.i.b.a aVar = (N4.i.b.a) dVarA.f12834x.get(gVar.f12853c);
                return (aVar != null ? aVar.f12808b : 4) == 3;
            }

            public final void v(boolean z10, boolean z11) {
                CheckBox checkBox = this.f32394D;
                checkBox.setEnabled(false);
                this.f32399y.setEnabled(false);
                checkBox.setChecked(z10);
                if (z10) {
                    this.f32400z.setVisibility(4);
                    this.f32391A.setVisibility(0);
                }
                if (z11) {
                    h.this.w(this.f32393C, z10 ? this.f32396F : 0);
                }
            }
        }

        public h() {
            this.f32367e = LayoutInflater.from(q.this.f32314H);
            Context context = q.this.f32314H;
            this.f32368f = s.d(context, R.attr.mediaRouteDefaultIconDrawable);
            this.f32369g = s.d(context, R.attr.mediaRouteTvIconDrawable);
            this.f32370h = s.d(context, R.attr.mediaRouteSpeakerIconDrawable);
            this.f32371i = s.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
            this.f32373k = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
            this.l = new AccelerateDecelerateInterpolator();
            z();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int d() {
            return this.f32366d.size() + 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int f(int i10) {
            f fVar;
            if (i10 == 0) {
                fVar = this.f32372j;
            } else {
                fVar = this.f32366d.get(i10 - 1);
            }
            return fVar.f32390b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void l(RecyclerView.D d10, int i10) {
            N4.m.d dVarA;
            N4.i.b.a aVar;
            ArrayList<f> arrayList = this.f32366d;
            int i11 = (i10 == 0 ? this.f32372j : arrayList.get(i10 - 1)).f32390b;
            boolean z10 = true;
            f fVar = i10 == 0 ? this.f32372j : arrayList.get(i10 - 1);
            q qVar = q.this;
            int i12 = 0;
            if (i11 == 1) {
                qVar.f32322X.put(((N4.m.g) fVar.f32389a).f12853c, (f) d10);
                d dVar = (d) d10;
                q qVar2 = q.this;
                if (qVar2.f32350u0 && Collections.unmodifiableList(qVar2.f32337j.f12871v).size() > 1) {
                    i12 = dVar.f32387z;
                }
                View view = dVar.f33215a;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = i12;
                view.setLayoutParams(layoutParams);
                N4.m.g gVar = (N4.m.g) fVar.f32389a;
                dVar.s(gVar);
                dVar.f32386y.setText(gVar.f12854d);
                return;
            }
            if (i11 == 2) {
                ((e) d10).f32388u.setText(fVar.f32389a.toString());
                return;
            }
            float f10 = 1.0f;
            if (i11 != 3) {
                if (i11 != 4) {
                    throw new IllegalStateException();
                }
                c cVar = (c) d10;
                N4.m.g gVar2 = (N4.m.g) fVar.f32389a;
                cVar.f32384z = gVar2;
                ImageView imageView = cVar.f32381v;
                imageView.setVisibility(0);
                cVar.w.setVisibility(4);
                h hVar = h.this;
                List listUnmodifiableList = Collections.unmodifiableList(q.this.f32337j.f12871v);
                if (listUnmodifiableList.size() == 1 && listUnmodifiableList.get(0) == gVar2) {
                    f10 = cVar.f32383y;
                }
                View view2 = cVar.f32380u;
                view2.setAlpha(f10);
                view2.setOnClickListener(new r(cVar));
                imageView.setImageDrawable(hVar.x(gVar2));
                cVar.f32382x.setText(gVar2.f12854d);
                return;
            }
            qVar.f32322X.put(((N4.m.g) fVar.f32389a).f12853c, (f) d10);
            g gVar3 = (g) d10;
            N4.m.g gVar4 = (N4.m.g) fVar.f32389a;
            h hVar2 = h.this;
            q qVar3 = q.this;
            if (gVar4 == qVar3.f32337j && Collections.unmodifiableList(gVar4.f12871v).size() > 0) {
                for (N4.m.g gVar5 : Collections.unmodifiableList(gVar4.f12871v)) {
                    if (!qVar3.l.contains(gVar5)) {
                        gVar4 = gVar5;
                        break;
                    }
                }
            }
            gVar3.s(gVar4);
            Drawable drawableX = hVar2.x(gVar4);
            ImageView imageView2 = gVar3.f32400z;
            imageView2.setImageDrawable(drawableX);
            gVar3.f32392B.setText(gVar4.f12854d);
            CheckBox checkBox = gVar3.f32394D;
            checkBox.setVisibility(0);
            boolean zU = gVar3.u(gVar4);
            boolean z11 = !qVar3.f32352y.contains(gVar4) && (!gVar3.u(gVar4) || Collections.unmodifiableList(qVar3.f32337j.f12871v).size() >= 2) && !(gVar3.u(gVar4) && ((dVarA = qVar3.f32337j.a()) == null || (aVar = (N4.i.b.a) dVarA.f12834x.get(gVar4.f12853c)) == null || !aVar.f12809c));
            checkBox.setChecked(zU);
            gVar3.f32391A.setVisibility(4);
            imageView2.setVisibility(0);
            View view3 = gVar3.f32399y;
            view3.setEnabled(z11);
            checkBox.setEnabled(z11);
            gVar3.f32362v.setEnabled(z11 || zU);
            if (!z11 && !zU) {
                z10 = false;
            }
            gVar3.w.setEnabled(z10);
            g.a aVar2 = gVar3.f32397G;
            view3.setOnClickListener(aVar2);
            checkBox.setOnClickListener(aVar2);
            if (zU && !gVar3.f32361u.e()) {
                i12 = gVar3.f32396F;
            }
            RelativeLayout relativeLayout = gVar3.f32393C;
            ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
            layoutParams2.height = i12;
            relativeLayout.setLayoutParams(layoutParams2);
            float f11 = gVar3.f32395E;
            view3.setAlpha((z11 || zU) ? 1.0f : f11);
            if (!z11 && zU) {
                f10 = f11;
            }
            checkBox.setAlpha(f10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
            LayoutInflater layoutInflater = this.f32367e;
            if (i10 == 1) {
                return new d(layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
            }
            if (i10 == 2) {
                return new e(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
            }
            if (i10 == 3) {
                return new g(layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
            }
            if (i10 == 4) {
                return new c(layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
            }
            throw new IllegalStateException();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void s(RecyclerView.D d10) {
            q.this.f32322X.values().remove(d10);
        }

        public final void w(View view, int i10) {
            a aVar = new a(view, i10, view.getLayoutParams().height);
            aVar.setAnimationListener(new b());
            aVar.setDuration(this.f32373k);
            aVar.setInterpolator(this.l);
            view.startAnimation(aVar);
        }

        public final Drawable x(N4.m.g gVar) {
            Uri uri = gVar.f12856f;
            if (uri != null) {
                try {
                    Drawable drawableCreateFromStream = Drawable.createFromStream(q.this.f32314H.getContentResolver().openInputStream(uri), null);
                    if (drawableCreateFromStream != null) {
                        return drawableCreateFromStream;
                    }
                } catch (IOException unused) {
                    uri.toString();
                }
            }
            int i10 = gVar.f12863n;
            if (i10 == 1) {
                return this.f32369g;
            }
            if (i10 != 2) {
                return gVar.e() ? this.f32371i : this.f32368f;
            }
            return this.f32370h;
        }

        public final void y() {
            q qVar = q.this;
            ArrayList arrayList = qVar.f32352y;
            arrayList.clear();
            ArrayList arrayList2 = qVar.l;
            ArrayList arrayList3 = new ArrayList();
            N4.m.d dVarA = qVar.f32337j.a();
            if (dVarA != null) {
                N4.m.f fVar = qVar.f32337j.f12851a;
                fVar.getClass();
                N4.m.b();
                for (N4.m.g gVar : Collections.unmodifiableList(fVar.f12847b)) {
                    if (dVarA.o(gVar)) {
                        arrayList3.add(gVar);
                    }
                }
            }
            HashSet hashSet = new HashSet(arrayList2);
            hashSet.removeAll(arrayList3);
            arrayList.addAll(hashSet);
            g();
        }

        public final void z() {
            ArrayList<f> arrayList = this.f32366d;
            arrayList.clear();
            q qVar = q.this;
            this.f32372j = new f(qVar.f32337j, 1);
            ArrayList arrayList2 = qVar.f32339k;
            if (arrayList2.isEmpty()) {
                arrayList.add(new f(qVar.f32337j, 3));
            } else {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new f((N4.m.g) it.next(), 3));
                }
            }
            ArrayList<N4.m.g> arrayList3 = qVar.l;
            boolean z10 = false;
            if (!arrayList3.isEmpty()) {
                boolean z11 = false;
                for (N4.m.g gVar : arrayList3) {
                    if (!arrayList2.contains(gVar)) {
                        if (!z11) {
                            qVar.f32337j.getClass();
                            N4.i.b bVarB = N4.m.g.b();
                            String strJ = bVarB != null ? bVarB.j() : null;
                            if (TextUtils.isEmpty(strJ)) {
                                strJ = qVar.f32314H.getString(R.string.mr_dialog_groupable_header);
                            }
                            arrayList.add(new f(strJ, 2));
                            z11 = true;
                        }
                        arrayList.add(new f(gVar, 3));
                    }
                }
            }
            ArrayList<N4.m.g> arrayList4 = qVar.f32351x;
            if (!arrayList4.isEmpty()) {
                for (N4.m.g gVar2 : arrayList4) {
                    N4.m.g gVar3 = qVar.f32337j;
                    if (gVar3 != gVar2) {
                        if (!z10) {
                            gVar3.getClass();
                            N4.i.b bVarB2 = N4.m.g.b();
                            String strK = bVarB2 != null ? bVarB2.k() : null;
                            if (TextUtils.isEmpty(strK)) {
                                strK = qVar.f32314H.getString(R.string.mr_dialog_transferable_header);
                            }
                            arrayList.add(new f(strK, 2));
                            z10 = true;
                        }
                        arrayList.add(new f(gVar2, 4));
                    }
                }
            }
            y();
        }

        /* JADX INFO: compiled from: MusicApp */
        public class b implements Animation.AnimationListener {
            public b() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                q qVar = q.this;
                qVar.f32325a0 = false;
                qVar.n();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                q.this.f32325a0 = true;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }
        }
    }
}
