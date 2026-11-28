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
import p041Bj.C0433a;
import p278N4.AbstractC3828i;
import p278N4.C3820a;
import p278N4.C3831l;
import p278N4.C3832m;
import p442V4.C7042b;
import p722k.DialogC19623r;

/* JADX INFO: renamed from: androidx.mediarouter.app.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class DialogC9262q extends DialogC19623r {

    /* JADX INFO: renamed from: v0 */
    public static final /* synthetic */ int f32802v0 = 0;

    /* JADX INFO: renamed from: H */
    public final Context f32803H;

    /* JADX INFO: renamed from: L */
    public boolean f32804L;

    /* JADX INFO: renamed from: M */
    public boolean f32805M;

    /* JADX INFO: renamed from: Q */
    public long f32806Q;

    /* JADX INFO: renamed from: T */
    public final a f32807T;

    /* JADX INFO: renamed from: U */
    public RecyclerView f32808U;

    /* JADX INFO: renamed from: V */
    public h f32809V;

    /* JADX INFO: renamed from: W */
    public j f32810W;

    /* JADX INFO: renamed from: X */
    public HashMap f32811X;

    /* JADX INFO: renamed from: Y */
    public C3832m.g f32812Y;

    /* JADX INFO: renamed from: Z */
    public HashMap f32813Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f32814a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f32815b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f32816c0;

    /* JADX INFO: renamed from: d0 */
    public ImageButton f32817d0;

    /* JADX INFO: renamed from: e0 */
    public Button f32818e0;

    /* JADX INFO: renamed from: f */
    public final C3832m f32819f;

    /* JADX INFO: renamed from: f0 */
    public ImageView f32820f0;

    /* JADX INFO: renamed from: g */
    public final g f32821g;

    /* JADX INFO: renamed from: g0 */
    public View f32822g0;

    /* JADX INFO: renamed from: h */
    public C3831l f32823h;

    /* JADX INFO: renamed from: h0 */
    public ImageView f32824h0;

    /* JADX INFO: renamed from: i0 */
    public TextView f32825i0;

    /* JADX INFO: renamed from: j */
    public C3832m.g f32826j;

    /* JADX INFO: renamed from: j0 */
    public TextView f32827j0;

    /* JADX INFO: renamed from: k */
    public final ArrayList f32828k;

    /* JADX INFO: renamed from: k0 */
    public String f32829k0;

    /* JADX INFO: renamed from: l */
    public final ArrayList f32830l;

    /* JADX INFO: renamed from: l0 */
    public MediaControllerCompat f32831l0;

    /* JADX INFO: renamed from: m0 */
    public final e f32832m0;

    /* JADX INFO: renamed from: n0 */
    public MediaDescriptionCompat f32833n0;

    /* JADX INFO: renamed from: o0 */
    public d f32834o0;

    /* JADX INFO: renamed from: p0 */
    public Bitmap f32835p0;

    /* JADX INFO: renamed from: q0 */
    public Uri f32836q0;

    /* JADX INFO: renamed from: r0 */
    public boolean f32837r0;

    /* JADX INFO: renamed from: s0 */
    public Bitmap f32838s0;

    /* JADX INFO: renamed from: t0 */
    public int f32839t0;

    /* JADX INFO: renamed from: u0 */
    public final boolean f32840u0;

    /* JADX INFO: renamed from: x */
    public final ArrayList f32841x;

    /* JADX INFO: renamed from: y */
    public final ArrayList f32842y;

    /* JADX INFO: renamed from: androidx.mediarouter.app.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            DialogC9262q dialogC9262q = DialogC9262q.this;
            if (i10 == 1) {
                dialogC9262q.m13084m();
            } else if (i10 == 2 && dialogC9262q.f32812Y != null) {
                dialogC9262q.f32812Y = null;
                dialogC9262q.m13085n();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DialogC9262q.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DialogC9262q dialogC9262q = DialogC9262q.this;
            if (dialogC9262q.f32826j.m5904g()) {
                dialogC9262q.f32819f.getClass();
                C3832m.m5888m(2);
            }
            dialogC9262q.dismiss();
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.q$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends AsyncTask<Void, Void, Bitmap> {

        /* JADX INFO: renamed from: a */
        public final Bitmap f32846a;

        /* JADX INFO: renamed from: b */
        public final Uri f32847b;

        /* JADX INFO: renamed from: c */
        public int f32848c;

        public d() {
            MediaDescriptionCompat mediaDescriptionCompat = DialogC9262q.this.f32833n0;
            Bitmap bitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f29606e;
            if (bitmap != null && bitmap.isRecycled()) {
                bitmap = null;
            }
            this.f32846a = bitmap;
            MediaDescriptionCompat mediaDescriptionCompat2 = DialogC9262q.this.f32833n0;
            this.f32847b = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.f29607f : null;
        }

        /* JADX INFO: renamed from: a */
        public final BufferedInputStream m13086a(Uri uri) throws IOException {
            InputStream inputStreamOpenInputStream;
            String lowerCase = uri.getScheme().toLowerCase();
            if ("android.resource".equals(lowerCase) || GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equals(lowerCase) || "file".equals(lowerCase)) {
                inputStreamOpenInputStream = DialogC9262q.this.f32803H.getContentResolver().openInputStream(uri);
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
            BufferedInputStream bufferedInputStreamM13086a;
            InputStream inputStream2 = null;
            Bitmap bitmapDecodeStream = this.f32846a;
            if (bitmapDecodeStream == null) {
                Uri uri = this.f32847b;
                try {
                    if (uri != null) {
                        try {
                            bufferedInputStreamM13086a = m13086a(uri);
                            try {
                                try {
                                    if (bufferedInputStreamM13086a == null) {
                                        Objects.toString(uri);
                                        if (bufferedInputStreamM13086a == null) {
                                            return null;
                                        }
                                    } else {
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inJustDecodeBounds = true;
                                        BitmapFactory.decodeStream(bufferedInputStreamM13086a, null, options);
                                        if (options.outWidth != 0 && options.outHeight != 0) {
                                            try {
                                                bufferedInputStreamM13086a.reset();
                                            } catch (IOException unused) {
                                                bufferedInputStreamM13086a.close();
                                                bufferedInputStreamM13086a = m13086a(uri);
                                                if (bufferedInputStreamM13086a == null) {
                                                    Objects.toString(uri);
                                                    if (bufferedInputStreamM13086a == null) {
                                                        return null;
                                                    }
                                                }
                                                bufferedInputStreamM13086a.close();
                                                return null;
                                            }
                                            options.inJustDecodeBounds = false;
                                            options.inSampleSize = Math.max(1, Integer.highestOneBit(options.outHeight / DialogC9262q.this.f32803H.getResources().getDimensionPixelSize(R.dimen.mr_cast_meta_art_size)));
                                            if (isCancelled()) {
                                                bufferedInputStreamM13086a.close();
                                                return null;
                                            }
                                            bitmapDecodeStream = BitmapFactory.decodeStream(bufferedInputStreamM13086a, null, options);
                                            try {
                                                bufferedInputStreamM13086a.close();
                                            } catch (IOException unused2) {
                                            }
                                        }
                                    }
                                    bufferedInputStreamM13086a.close();
                                    return null;
                                } catch (IOException unused3) {
                                    return null;
                                }
                            } catch (IOException unused4) {
                                Objects.toString(uri);
                                if (bufferedInputStreamM13086a != null) {
                                    try {
                                        bufferedInputStreamM13086a.close();
                                    } catch (IOException unused5) {
                                    }
                                }
                                bitmapDecodeStream = null;
                            }
                        } catch (IOException unused6) {
                            bufferedInputStreamM13086a = null;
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
                this.f32848c = Collections.unmodifiableList(arrayList).isEmpty() ? 0 : ((C7042b.d) Collections.unmodifiableList(arrayList).get(0)).f23788d;
            }
            return bitmapDecodeStream;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            DialogC9262q dialogC9262q = DialogC9262q.this;
            dialogC9262q.f32834o0 = null;
            Bitmap bitmap3 = dialogC9262q.f32835p0;
            Bitmap bitmap4 = this.f32846a;
            boolean zEquals = Objects.equals(bitmap3, bitmap4);
            Uri uri = this.f32847b;
            if (zEquals && Objects.equals(dialogC9262q.f32836q0, uri)) {
                return;
            }
            dialogC9262q.f32835p0 = bitmap4;
            dialogC9262q.f32838s0 = bitmap2;
            dialogC9262q.f32836q0 = uri;
            dialogC9262q.f32839t0 = this.f32848c;
            dialogC9262q.f32837r0 = true;
            dialogC9262q.m13082k();
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            DialogC9262q dialogC9262q = DialogC9262q.this;
            dialogC9262q.f32837r0 = false;
            dialogC9262q.f32838s0 = null;
            dialogC9262q.f32839t0 = 0;
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.q$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class e extends MediaControllerCompat.AbstractC8568a {
        public e() {
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC8568a
        /* JADX INFO: renamed from: a */
        public final void mo11099a(MediaMetadataCompat mediaMetadataCompat) {
            MediaDescriptionCompat mediaDescriptionCompatM11073a = mediaMetadataCompat == null ? null : mediaMetadataCompat.m11073a();
            DialogC9262q dialogC9262q = DialogC9262q.this;
            dialogC9262q.f32833n0 = mediaDescriptionCompatM11073a;
            dialogC9262q.m13078f();
            dialogC9262q.m13082k();
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC8568a
        /* JADX INFO: renamed from: c */
        public final void mo11101c() {
            DialogC9262q dialogC9262q = DialogC9262q.this;
            MediaControllerCompat mediaControllerCompat = dialogC9262q.f32831l0;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.m11090e(dialogC9262q.f32832m0);
                dialogC9262q.f32831l0 = null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.q$f */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class f extends RecyclerView.AbstractC9399D {

        /* JADX INFO: renamed from: u */
        public C3832m.g f32851u;

        /* JADX INFO: renamed from: v */
        public final ImageButton f32852v;

        /* JADX INFO: renamed from: w */
        public final MediaRouteVolumeSlider f32853w;

        /* JADX INFO: renamed from: androidx.mediarouter.app.q$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int iMax;
                f fVar = f.this;
                DialogC9262q dialogC9262q = DialogC9262q.this;
                if (dialogC9262q.f32812Y != null) {
                    dialogC9262q.f32807T.removeMessages(2);
                }
                DialogC9262q dialogC9262q2 = DialogC9262q.this;
                dialogC9262q2.f32812Y = fVar.f32851u;
                boolean zIsActivated = view.isActivated();
                boolean z10 = !zIsActivated;
                if (zIsActivated) {
                    Integer num = (Integer) dialogC9262q2.f32813Z.get(fVar.f32851u.f13012c);
                    iMax = num == null ? 1 : Math.max(1, num.intValue());
                } else {
                    iMax = 0;
                }
                fVar.m13088t(z10);
                fVar.f32853w.setProgress(iMax);
                fVar.f32851u.m5907j(iMax);
                dialogC9262q2.f32807T.sendEmptyMessageDelayed(2, 500L);
            }
        }

        public f(View view, ImageButton imageButton, MediaRouteVolumeSlider mediaRouteVolumeSlider) {
            int color;
            int color2;
            super(view);
            this.f32852v = imageButton;
            this.f32853w = mediaRouteVolumeSlider;
            Context context = DialogC9262q.this.f32803H;
            Drawable drawableM810f = C0433a.m810f(context, R.drawable.mr_cast_mute_button);
            if (C9264s.m13102h(context)) {
                drawableM810f.setTint(context.getColor(R.color.mr_dynamic_dialog_icon_light));
            }
            imageButton.setImageDrawable(drawableM810f);
            Context context2 = DialogC9262q.this.f32803H;
            if (C9264s.m13102h(context2)) {
                color = context2.getColor(R.color.mr_cast_progressbar_progress_and_thumb_light);
                color2 = context2.getColor(R.color.mr_cast_progressbar_background_light);
            } else {
                color = context2.getColor(R.color.mr_cast_progressbar_progress_and_thumb_dark);
                color2 = context2.getColor(R.color.mr_cast_progressbar_background_dark);
            }
            mediaRouteVolumeSlider.m13049a(color, color2);
        }

        /* JADX INFO: renamed from: s */
        public final void m13087s(C3832m.g gVar) {
            this.f32851u = gVar;
            int i10 = gVar.f13025p;
            boolean z10 = i10 == 0;
            ImageButton imageButton = this.f32852v;
            imageButton.setActivated(z10);
            imageButton.setOnClickListener(new a());
            C3832m.g gVar2 = this.f32851u;
            MediaRouteVolumeSlider mediaRouteVolumeSlider = this.f32853w;
            mediaRouteVolumeSlider.setTag(gVar2);
            mediaRouteVolumeSlider.setMax(gVar.f13026q);
            mediaRouteVolumeSlider.setProgress(i10);
            mediaRouteVolumeSlider.setOnSeekBarChangeListener(DialogC9262q.this.f32810W);
        }

        /* JADX INFO: renamed from: t */
        public final void m13088t(boolean z10) {
            ImageButton imageButton = this.f32852v;
            if (imageButton.isActivated() == z10) {
                return;
            }
            imageButton.setActivated(z10);
            DialogC9262q dialogC9262q = DialogC9262q.this;
            if (z10) {
                dialogC9262q.f32813Z.put(this.f32851u.f13012c, Integer.valueOf(this.f32853w.getProgress()));
            } else {
                dialogC9262q.f32813Z.remove(this.f32851u.f13012c);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.q$g */
    /* JADX INFO: compiled from: MusicApp */
    public final class g extends C3832m.a {
        public g() {
        }

        @Override // p278N4.C3832m.a
        public final void onRouteAdded(C3832m c3832m, C3832m.g gVar) {
            DialogC9262q.this.m13084m();
        }

        @Override // p278N4.C3832m.a
        public final void onRouteChanged(C3832m c3832m, C3832m.g gVar) {
            C3832m.d dVarM5899a;
            DialogC9262q dialogC9262q = DialogC9262q.this;
            if (gVar == dialogC9262q.f32826j) {
                gVar.getClass();
                if (C3832m.g.m5898b() != null) {
                    C3832m.f fVar = gVar.f13010a;
                    fVar.getClass();
                    C3832m.m5878b();
                    for (C3832m.g gVar2 : Collections.unmodifiableList(fVar.f13006b)) {
                        if (!Collections.unmodifiableList(dialogC9262q.f32826j.f13031v).contains(gVar2) && (dVarM5899a = dialogC9262q.f32826j.m5899a()) != null && dVarM5899a.m5894o(gVar2) && !dialogC9262q.f32830l.contains(gVar2)) {
                            dialogC9262q.m13085n();
                            dialogC9262q.m13083l();
                            return;
                        }
                    }
                }
            }
            dialogC9262q.m13084m();
        }

        @Override // p278N4.C3832m.a
        public final void onRouteRemoved(C3832m c3832m, C3832m.g gVar) {
            DialogC9262q.this.m13084m();
        }

        @Override // p278N4.C3832m.a
        public final void onRouteSelected(C3832m c3832m, C3832m.g gVar) {
            DialogC9262q dialogC9262q = DialogC9262q.this;
            dialogC9262q.f32826j = gVar;
            dialogC9262q.m13085n();
            dialogC9262q.m13083l();
        }

        @Override // p278N4.C3832m.a
        public final void onRouteUnselected(C3832m c3832m, C3832m.g gVar) {
            DialogC9262q.this.m13084m();
        }

        @Override // p278N4.C3832m.a
        public final void onRouteVolumeChanged(C3832m c3832m, C3832m.g gVar) {
            f fVar;
            int i10 = gVar.f13025p;
            int i11 = DialogC9262q.f32802v0;
            DialogC9262q dialogC9262q = DialogC9262q.this;
            if (dialogC9262q.f32812Y == gVar || (fVar = (f) dialogC9262q.f32811X.get(gVar.f13012c)) == null) {
                return;
            }
            int i12 = fVar.f32851u.f13025p;
            fVar.m13088t(i12 == 0);
            fVar.f32853w.setProgress(i12);
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.q$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements Comparator<C3832m.g> {

        /* JADX INFO: renamed from: a */
        public static final i f32895a = new i();

        @Override // java.util.Comparator
        public final int compare(C3832m.g gVar, C3832m.g gVar2) {
            return gVar.f13013d.compareToIgnoreCase(gVar2.f13013d);
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.q$j */
    /* JADX INFO: compiled from: MusicApp */
    public class j implements SeekBar.OnSeekBarChangeListener {
        public j() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            if (z10) {
                C3832m.g gVar = (C3832m.g) seekBar.getTag();
                f fVar = (f) DialogC9262q.this.f32811X.get(gVar.f13012c);
                if (fVar != null) {
                    fVar.m13088t(i10 == 0);
                }
                gVar.m5907j(i10);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            DialogC9262q dialogC9262q = DialogC9262q.this;
            if (dialogC9262q.f32812Y != null) {
                dialogC9262q.f32807T.removeMessages(2);
            }
            dialogC9262q.f32812Y = (C3832m.g) seekBar.getTag();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            DialogC9262q.this.f32807T.sendEmptyMessageDelayed(2, 500L);
        }
    }

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DialogC9262q(Context context) {
        ContextThemeWrapper contextThemeWrapperM13095a = C9264s.m13095a(0, context, false);
        int iM13101g = C9264s.m13101g(contextThemeWrapperM13095a, R.attr.mediaRouteTheme);
        super(contextThemeWrapperM13095a, iM13101g == 0 ? C9264s.m13099e(contextThemeWrapperM13095a) : iM13101g);
        this.f32823h = C3831l.f12980c;
        this.f32828k = new ArrayList();
        this.f32830l = new ArrayList();
        this.f32841x = new ArrayList();
        this.f32842y = new ArrayList();
        this.f32807T = new a();
        Context context2 = getContext();
        this.f32803H = context2;
        this.f32819f = C3832m.m5880d(context2);
        this.f32840u0 = C3832m.m5884h();
        this.f32821g = new g();
        this.f32826j = C3832m.m5883g();
        this.f32832m0 = new e();
        m13079h(C3832m.m5881e());
    }

    /* JADX INFO: renamed from: e */
    public final void m13077e(List<C3832m.g> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C3832m.g gVar = list.get(size);
            if (gVar.m5901d() || !gVar.f13016g || !gVar.m5905h(this.f32823h) || this.f32826j == gVar) {
                list.remove(size);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m13078f() {
        MediaDescriptionCompat mediaDescriptionCompat = this.f32833n0;
        Bitmap bitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f29606e;
        Uri uri = mediaDescriptionCompat != null ? mediaDescriptionCompat.f29607f : null;
        d dVar = this.f32834o0;
        Bitmap bitmap2 = dVar == null ? this.f32835p0 : dVar.f32846a;
        Uri uri2 = dVar == null ? this.f32836q0 : dVar.f32847b;
        if (bitmap2 != bitmap || (bitmap2 == null && !Objects.equals(uri2, uri))) {
            d dVar2 = this.f32834o0;
            if (dVar2 != null) {
                dVar2.cancel(true);
            }
            d dVar3 = new d();
            this.f32834o0 = dVar3;
            dVar3.execute(new Void[0]);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m13079h(MediaSessionCompat.Token token) {
        MediaControllerCompat mediaControllerCompat = this.f32831l0;
        e eVar = this.f32832m0;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.m11090e(eVar);
            this.f32831l0 = null;
        }
        if (token != null && this.f32805M) {
            MediaControllerCompat mediaControllerCompat2 = new MediaControllerCompat(this.f32803H, token);
            this.f32831l0 = mediaControllerCompat2;
            mediaControllerCompat2.m11089d(eVar, null);
            MediaMetadataCompat mediaMetadataCompatM11087b = this.f32831l0.m11087b();
            this.f32833n0 = mediaMetadataCompatM11087b != null ? mediaMetadataCompatM11087b.m11073a() : null;
            m13078f();
            m13082k();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m13080i(C3831l c3831l) {
        if (c3831l == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.f32823h.equals(c3831l)) {
            return;
        }
        this.f32823h = c3831l;
        if (this.f32805M) {
            C3832m c3832m = this.f32819f;
            g gVar = this.f32821g;
            c3832m.m5890j(gVar);
            c3832m.m5889a(c3831l, gVar, 1);
            m13083l();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m13081j() {
        Context context = this.f32803H;
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : C9259n.m13073a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        this.f32835p0 = null;
        this.f32836q0 = null;
        m13078f();
        m13082k();
        m13084m();
    }

    /* JADX INFO: renamed from: k */
    public final void m13082k() {
        Bitmap bitmap;
        if ((this.f32812Y != null || this.f32814a0) ? true : !this.f32804L) {
            this.f32816c0 = true;
            return;
        }
        this.f32816c0 = false;
        if (!this.f32826j.m5904g() || this.f32826j.m5901d()) {
            dismiss();
        }
        if (!this.f32837r0 || (((bitmap = this.f32838s0) != null && bitmap.isRecycled()) || this.f32838s0 == null)) {
            Bitmap bitmap2 = this.f32838s0;
            if (bitmap2 != null && bitmap2.isRecycled()) {
                Objects.toString(this.f32838s0);
            }
            this.f32824h0.setVisibility(8);
            this.f32822g0.setVisibility(8);
            this.f32820f0.setImageBitmap(null);
        } else {
            this.f32824h0.setVisibility(0);
            this.f32824h0.setImageBitmap(this.f32838s0);
            this.f32824h0.setBackgroundColor(this.f32839t0);
            this.f32822g0.setVisibility(0);
            Bitmap bitmap3 = this.f32838s0;
            RenderScript renderScriptCreate = RenderScript.create(this.f32803H);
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
            this.f32820f0.setImageBitmap(bitmapCopy);
        }
        this.f32837r0 = false;
        this.f32838s0 = null;
        this.f32839t0 = 0;
        MediaDescriptionCompat mediaDescriptionCompat = this.f32833n0;
        CharSequence charSequence = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.f29603b;
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        MediaDescriptionCompat mediaDescriptionCompat2 = this.f32833n0;
        CharSequence charSequence2 = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.f29604c : null;
        boolean zIsEmpty2 = TextUtils.isEmpty(charSequence2);
        if (zIsEmpty) {
            this.f32825i0.setText(this.f32829k0);
        } else {
            this.f32825i0.setText(charSequence);
        }
        if (zIsEmpty2) {
            this.f32827j0.setVisibility(8);
        } else {
            this.f32827j0.setText(charSequence2);
            this.f32827j0.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public final void m13083l() {
        ArrayList arrayList = this.f32828k;
        arrayList.clear();
        ArrayList arrayList2 = this.f32830l;
        arrayList2.clear();
        ArrayList arrayList3 = this.f32841x;
        arrayList3.clear();
        arrayList.addAll(Collections.unmodifiableList(this.f32826j.f13031v));
        C3832m.d dVarM5899a = this.f32826j.m5899a();
        if (dVarM5899a != null) {
            C3832m.f fVar = this.f32826j.f13010a;
            fVar.getClass();
            C3832m.m5878b();
            for (C3832m.g gVar : Collections.unmodifiableList(fVar.f13006b)) {
                if (dVarM5899a.m5894o(gVar)) {
                    arrayList2.add(gVar);
                }
                AbstractC3828i.b.a aVar = (AbstractC3828i.b.a) dVarM5899a.f12993x.get(gVar.f13012c);
                if (aVar != null && aVar.f12969e) {
                    arrayList3.add(gVar);
                }
            }
        }
        m13077e(arrayList2);
        m13077e(arrayList3);
        i iVar = i.f32895a;
        Collections.sort(arrayList, iVar);
        Collections.sort(arrayList2, iVar);
        Collections.sort(arrayList3, iVar);
        this.f32809V.m13092z();
    }

    /* JADX INFO: renamed from: m */
    public final void m13084m() {
        if (this.f32805M) {
            if (SystemClock.uptimeMillis() - this.f32806Q < 300) {
                a aVar = this.f32807T;
                aVar.removeMessages(1);
                aVar.sendEmptyMessageAtTime(1, this.f32806Q + 300);
                return;
            }
            if ((this.f32812Y != null || this.f32814a0) ? true : !this.f32804L) {
                this.f32815b0 = true;
                return;
            }
            this.f32815b0 = false;
            if (!this.f32826j.m5904g() || this.f32826j.m5901d()) {
                dismiss();
            }
            this.f32806Q = SystemClock.uptimeMillis();
            this.f32809V.m13091y();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m13085n() {
        if (this.f32815b0) {
            m13084m();
        }
        if (this.f32816c0) {
            m13082k();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f32805M = true;
        this.f32819f.m5889a(this.f32823h, this.f32821g, 1);
        m13083l();
        m13079h(C3832m.m5881e());
    }

    @Override // p722k.DialogC19623r, p609e.DialogC18202m, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_cast_dialog);
        Context context = this.f32803H;
        getWindow().getDecorView().setBackgroundColor(context.getColor(C9264s.m13102h(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        ImageButton imageButton = (ImageButton) findViewById(R.id.mr_cast_close_button);
        this.f32817d0 = imageButton;
        imageButton.setColorFilter(-1);
        this.f32817d0.setOnClickListener(new b());
        Button button = (Button) findViewById(R.id.mr_cast_stop_button);
        this.f32818e0 = button;
        button.setTextColor(-1);
        this.f32818e0.setOnClickListener(new c());
        this.f32809V = new h();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_cast_list);
        this.f32808U = recyclerView;
        recyclerView.setAdapter(this.f32809V);
        this.f32808U.setLayoutManager(new LinearLayoutManager(1));
        this.f32810W = new j();
        this.f32811X = new HashMap();
        this.f32813Z = new HashMap();
        this.f32820f0 = (ImageView) findViewById(R.id.mr_cast_meta_background);
        this.f32822g0 = findViewById(R.id.mr_cast_meta_black_scrim);
        this.f32824h0 = (ImageView) findViewById(R.id.mr_cast_meta_art);
        TextView textView = (TextView) findViewById(R.id.mr_cast_meta_title);
        this.f32825i0 = textView;
        textView.setTextColor(-1);
        TextView textView2 = (TextView) findViewById(R.id.mr_cast_meta_subtitle);
        this.f32827j0 = textView2;
        textView2.setTextColor(-1);
        this.f32829k0 = context.getResources().getString(R.string.mr_cast_dialog_title_view_placeholder);
        this.f32804L = true;
        m13081j();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f32805M = false;
        this.f32819f.m5890j(this.f32821g);
        this.f32807T.removeCallbacksAndMessages(null);
        m13079h(null);
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.q$h */
    /* JADX INFO: compiled from: MusicApp */
    public final class h extends RecyclerView.AbstractC9405f<RecyclerView.AbstractC9399D> {

        /* JADX INFO: renamed from: d */
        public final ArrayList<f> f32857d = new ArrayList<>();

        /* JADX INFO: renamed from: e */
        public final LayoutInflater f32858e;

        /* JADX INFO: renamed from: f */
        public final Drawable f32859f;

        /* JADX INFO: renamed from: g */
        public final Drawable f32860g;

        /* JADX INFO: renamed from: h */
        public final Drawable f32861h;

        /* JADX INFO: renamed from: i */
        public final Drawable f32862i;

        /* JADX INFO: renamed from: j */
        public f f32863j;

        /* JADX INFO: renamed from: k */
        public final int f32864k;

        /* JADX INFO: renamed from: l */
        public final AccelerateDecelerateInterpolator f32865l;

        /* JADX INFO: renamed from: androidx.mediarouter.app.q$h$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends Animation {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f32867a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f32868b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ View f32869c;

            public a(View view, int i10, int i11) {
                this.f32867a = i10;
                this.f32868b = i11;
                this.f32869c = view;
            }

            @Override // android.view.animation.Animation
            public final void applyTransformation(float f10, Transformation transformation) {
                int i10 = this.f32867a;
                int i11 = this.f32868b;
                int i12 = i11 + ((int) ((i10 - i11) * f10));
                int i13 = DialogC9262q.f32802v0;
                View view = this.f32869c;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = i12;
                view.setLayoutParams(layoutParams);
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.app.q$h$c */
        /* JADX INFO: compiled from: MusicApp */
        public class c extends RecyclerView.AbstractC9399D {

            /* JADX INFO: renamed from: u */
            public final View f32872u;

            /* JADX INFO: renamed from: v */
            public final ImageView f32873v;

            /* JADX INFO: renamed from: w */
            public final ProgressBar f32874w;

            /* JADX INFO: renamed from: x */
            public final TextView f32875x;

            /* JADX INFO: renamed from: y */
            public final float f32876y;

            /* JADX INFO: renamed from: z */
            public C3832m.g f32877z;

            public c(View view) {
                super(view);
                this.f32872u = view;
                this.f32873v = (ImageView) view.findViewById(R.id.mr_cast_group_icon);
                ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_cast_group_progress_bar);
                this.f32874w = progressBar;
                this.f32875x = (TextView) view.findViewById(R.id.mr_cast_group_name);
                this.f32876y = C9264s.m13097c(DialogC9262q.this.f32803H);
                C9264s.m13103i(DialogC9262q.this.f32803H, progressBar);
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.app.q$h$d */
        /* JADX INFO: compiled from: MusicApp */
        public class d extends f {

            /* JADX INFO: renamed from: y */
            public final TextView f32879y;

            /* JADX INFO: renamed from: z */
            public final int f32880z;

            public d(View view) {
                super(view, (ImageButton) view.findViewById(R.id.mr_cast_mute_button), (MediaRouteVolumeSlider) view.findViewById(R.id.mr_cast_volume_slider));
                this.f32879y = (TextView) view.findViewById(R.id.mr_group_volume_route_name);
                Resources resources = DialogC9262q.this.f32803H.getResources();
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                TypedValue typedValue = new TypedValue();
                resources.getValue(R.dimen.mr_dynamic_volume_group_list_item_height, typedValue, true);
                this.f32880z = (int) typedValue.getDimension(displayMetrics);
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.app.q$h$e */
        /* JADX INFO: compiled from: MusicApp */
        public class e extends RecyclerView.AbstractC9399D {

            /* JADX INFO: renamed from: u */
            public final TextView f32881u;

            public e(View view) {
                super(view);
                this.f32881u = (TextView) view.findViewById(R.id.mr_cast_header_name);
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.app.q$h$f */
        /* JADX INFO: compiled from: MusicApp */
        public class f {

            /* JADX INFO: renamed from: a */
            public final Object f32882a;

            /* JADX INFO: renamed from: b */
            public final int f32883b;

            public f(Object obj, int i10) {
                this.f32882a = obj;
                this.f32883b = i10;
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.app.q$h$g */
        /* JADX INFO: compiled from: MusicApp */
        public class g extends f {

            /* JADX INFO: renamed from: A */
            public final ProgressBar f32884A;

            /* JADX INFO: renamed from: B */
            public final TextView f32885B;

            /* JADX INFO: renamed from: C */
            public final RelativeLayout f32886C;

            /* JADX INFO: renamed from: D */
            public final CheckBox f32887D;

            /* JADX INFO: renamed from: E */
            public final float f32888E;

            /* JADX INFO: renamed from: F */
            public final int f32889F;

            /* JADX INFO: renamed from: G */
            public final a f32890G;

            /* JADX INFO: renamed from: y */
            public final View f32892y;

            /* JADX INFO: renamed from: z */
            public final ImageView f32893z;

            /* JADX INFO: renamed from: androidx.mediarouter.app.q$h$g$a */
            /* JADX INFO: compiled from: MusicApp */
            public class a implements View.OnClickListener {
                public a() {
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g gVar = g.this;
                    boolean zM13093u = gVar.m13093u(gVar.f32851u);
                    boolean z10 = !zM13093u;
                    boolean zM5902e = gVar.f32851u.m5902e();
                    h hVar = h.this;
                    if (zM13093u) {
                        DialogC9262q dialogC9262q = DialogC9262q.this;
                        C3832m.g gVar2 = gVar.f32851u;
                        dialogC9262q.f32819f.getClass();
                        if (gVar2 == null) {
                            throw new NullPointerException("route must not be null");
                        }
                        C3832m.m5878b();
                        C3820a c3820aM5879c = C3832m.m5879c();
                        C3832m.d dVarM5899a = c3820aM5879c.f12874d.m5899a();
                        if (dVarM5899a != null) {
                            AbstractC3828i.b.a aVar = (AbstractC3828i.b.a) dVarM5899a.f12993x.get(gVar2.f13012c);
                            if (aVar == null || !aVar.f12967c || !Collections.unmodifiableList(dVarM5899a.f13031v).contains(gVar2)) {
                                gVar2.toString();
                            } else if (Collections.unmodifiableList(dVarM5899a.f13031v).size() > 1) {
                                if (dVarM5899a.m5904g()) {
                                    AbstractC3828i.e eVar = c3820aM5879c.f12875e;
                                    if (!(eVar instanceof AbstractC3828i.b)) {
                                        throw new IllegalStateException("There is no currently selected dynamic group route.");
                                    }
                                    ((AbstractC3828i.b) eVar).mo5851n(gVar2.f13011b);
                                } else {
                                    if (dVarM5899a.m5893n() && c3820aM5879c.m5822f(dVarM5899a) != null) {
                                        throw null;
                                    }
                                    dVarM5899a.toString();
                                }
                            }
                        }
                    } else {
                        DialogC9262q dialogC9262q2 = DialogC9262q.this;
                        C3832m.g gVar3 = gVar.f32851u;
                        dialogC9262q2.f32819f.getClass();
                        if (gVar3 == null) {
                            throw new NullPointerException("route must not be null");
                        }
                        C3832m.m5878b();
                        C3820a c3820aM5879c2 = C3832m.m5879c();
                        C3832m.d dVarM5899a2 = c3820aM5879c2.f12874d.m5899a();
                        if (dVarM5899a2 != null) {
                            if (!dVarM5899a2.m5894o(gVar3) || Collections.unmodifiableList(dVarM5899a2.f13031v).contains(gVar3)) {
                                gVar3.toString();
                            } else if (dVarM5899a2.m5904g()) {
                                AbstractC3828i.e eVar2 = c3820aM5879c2.f12875e;
                                if (!(eVar2 instanceof AbstractC3828i.b)) {
                                    throw new IllegalStateException("There is no currently selected dynamic group route.");
                                }
                                ((AbstractC3828i.b) eVar2).mo5850m(gVar3.f13011b);
                            } else {
                                if (dVarM5899a2.m5893n() && c3820aM5879c2.m5822f(dVarM5899a2) != null) {
                                    throw null;
                                }
                                dVarM5899a2.toString();
                            }
                        }
                    }
                    gVar.m13094v(z10, !zM5902e);
                    if (zM5902e) {
                        List listUnmodifiableList = Collections.unmodifiableList(DialogC9262q.this.f32826j.f13031v);
                        for (C3832m.g gVar4 : Collections.unmodifiableList(gVar.f32851u.f13031v)) {
                            if (listUnmodifiableList.contains(gVar4) != z10) {
                                f fVar = (f) DialogC9262q.this.f32811X.get(gVar4.f13012c);
                                if (fVar instanceof g) {
                                    ((g) fVar).m13094v(z10, true);
                                }
                            }
                        }
                    }
                    C3832m.g gVar5 = gVar.f32851u;
                    DialogC9262q dialogC9262q3 = DialogC9262q.this;
                    List listUnmodifiableList2 = Collections.unmodifiableList(dialogC9262q3.f32826j.f13031v);
                    int iMax = Math.max(1, listUnmodifiableList2.size());
                    if (gVar5.m5902e()) {
                        Iterator it = Collections.unmodifiableList(gVar5.f13031v).iterator();
                        while (it.hasNext()) {
                            if (listUnmodifiableList2.contains((C3832m.g) it.next()) != z10) {
                                iMax += !zM13093u ? 1 : -1;
                            }
                        }
                    } else {
                        iMax += zM13093u ? -1 : 1;
                    }
                    DialogC9262q dialogC9262q4 = DialogC9262q.this;
                    boolean z11 = dialogC9262q4.f32840u0 && Collections.unmodifiableList(dialogC9262q4.f32826j.f13031v).size() > 1;
                    boolean z12 = dialogC9262q3.f32840u0 && iMax >= 2;
                    if (z11 != z12) {
                        RecyclerView.AbstractC9399D abstractC9399DM13450J = dialogC9262q3.f32808U.m13450J(0);
                        if (abstractC9399DM13450J instanceof d) {
                            d dVar = (d) abstractC9399DM13450J;
                            hVar.m13089w(dVar.f33718a, z12 ? dVar.f32880z : 0);
                        }
                    }
                }
            }

            public g(View view) {
                super(view, (ImageButton) view.findViewById(R.id.mr_cast_mute_button), (MediaRouteVolumeSlider) view.findViewById(R.id.mr_cast_volume_slider));
                this.f32890G = new a();
                this.f32892y = view;
                this.f32893z = (ImageView) view.findViewById(R.id.mr_cast_route_icon);
                ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_cast_route_progress_bar);
                this.f32884A = progressBar;
                this.f32885B = (TextView) view.findViewById(R.id.mr_cast_route_name);
                this.f32886C = (RelativeLayout) view.findViewById(R.id.mr_cast_volume_layout);
                CheckBox checkBox = (CheckBox) view.findViewById(R.id.mr_cast_checkbox);
                this.f32887D = checkBox;
                DialogC9262q dialogC9262q = DialogC9262q.this;
                Context context = dialogC9262q.f32803H;
                Drawable drawableM810f = C0433a.m810f(context, R.drawable.mr_cast_checkbox);
                if (C9264s.m13102h(context)) {
                    drawableM810f.setTint(context.getColor(R.color.mr_dynamic_dialog_icon_light));
                }
                checkBox.setButtonDrawable(drawableM810f);
                C9264s.m13103i(dialogC9262q.f32803H, progressBar);
                this.f32888E = C9264s.m13097c(dialogC9262q.f32803H);
                Resources resources = dialogC9262q.f32803H.getResources();
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                TypedValue typedValue = new TypedValue();
                resources.getValue(R.dimen.mr_dynamic_dialog_row_height, typedValue, true);
                this.f32889F = (int) typedValue.getDimension(displayMetrics);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: u */
            public final boolean m13093u(C3832m.g gVar) {
                if (gVar.m5904g()) {
                    return true;
                }
                C3832m.d dVarM5899a = DialogC9262q.this.f32826j.m5899a();
                if (dVarM5899a == null) {
                    return false;
                }
                AbstractC3828i.b.a aVar = (AbstractC3828i.b.a) dVarM5899a.f12993x.get(gVar.f13012c);
                return (aVar != null ? aVar.f12966b : 4) == 3;
            }

            /* JADX INFO: renamed from: v */
            public final void m13094v(boolean z10, boolean z11) {
                CheckBox checkBox = this.f32887D;
                checkBox.setEnabled(false);
                this.f32892y.setEnabled(false);
                checkBox.setChecked(z10);
                if (z10) {
                    this.f32893z.setVisibility(4);
                    this.f32884A.setVisibility(0);
                }
                if (z11) {
                    h.this.m13089w(this.f32886C, z10 ? this.f32889F : 0);
                }
            }
        }

        public h() {
            this.f32858e = LayoutInflater.from(DialogC9262q.this.f32803H);
            Context context = DialogC9262q.this.f32803H;
            this.f32859f = C9264s.m13098d(context, R.attr.mediaRouteDefaultIconDrawable);
            this.f32860g = C9264s.m13098d(context, R.attr.mediaRouteTvIconDrawable);
            this.f32861h = C9264s.m13098d(context, R.attr.mediaRouteSpeakerIconDrawable);
            this.f32862i = C9264s.m13098d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
            this.f32864k = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
            this.f32865l = new AccelerateDecelerateInterpolator();
            m13092z();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: d */
        public final int mo8627d() {
            return this.f32857d.size() + 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: f */
        public final int mo10768f(int i10) {
            f fVar;
            if (i10 == 0) {
                fVar = this.f32863j;
            } else {
                fVar = this.f32857d.get(i10 - 1);
            }
            return fVar.f32883b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: l */
        public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
            C3832m.d dVarM5899a;
            AbstractC3828i.b.a aVar;
            ArrayList<f> arrayList = this.f32857d;
            int i11 = (i10 == 0 ? this.f32863j : arrayList.get(i10 - 1)).f32883b;
            boolean z10 = true;
            f fVar = i10 == 0 ? this.f32863j : arrayList.get(i10 - 1);
            DialogC9262q dialogC9262q = DialogC9262q.this;
            int i12 = 0;
            if (i11 == 1) {
                dialogC9262q.f32811X.put(((C3832m.g) fVar.f32882a).f13012c, (f) abstractC9399D);
                d dVar = (d) abstractC9399D;
                DialogC9262q dialogC9262q2 = DialogC9262q.this;
                if (dialogC9262q2.f32840u0 && Collections.unmodifiableList(dialogC9262q2.f32826j.f13031v).size() > 1) {
                    i12 = dVar.f32880z;
                }
                View view = dVar.f33718a;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = i12;
                view.setLayoutParams(layoutParams);
                C3832m.g gVar = (C3832m.g) fVar.f32882a;
                dVar.m13087s(gVar);
                dVar.f32879y.setText(gVar.f13013d);
                return;
            }
            if (i11 == 2) {
                ((e) abstractC9399D).f32881u.setText(fVar.f32882a.toString());
                return;
            }
            float f10 = 1.0f;
            if (i11 != 3) {
                if (i11 != 4) {
                    throw new IllegalStateException();
                }
                c cVar = (c) abstractC9399D;
                C3832m.g gVar2 = (C3832m.g) fVar.f32882a;
                cVar.f32877z = gVar2;
                ImageView imageView = cVar.f32873v;
                imageView.setVisibility(0);
                cVar.f32874w.setVisibility(4);
                h hVar = h.this;
                List listUnmodifiableList = Collections.unmodifiableList(DialogC9262q.this.f32826j.f13031v);
                if (listUnmodifiableList.size() == 1 && listUnmodifiableList.get(0) == gVar2) {
                    f10 = cVar.f32876y;
                }
                View view2 = cVar.f32872u;
                view2.setAlpha(f10);
                view2.setOnClickListener(new ViewOnClickListenerC9263r(cVar));
                imageView.setImageDrawable(hVar.m13090x(gVar2));
                cVar.f32875x.setText(gVar2.f13013d);
                return;
            }
            dialogC9262q.f32811X.put(((C3832m.g) fVar.f32882a).f13012c, (f) abstractC9399D);
            g gVar3 = (g) abstractC9399D;
            C3832m.g gVar4 = (C3832m.g) fVar.f32882a;
            h hVar2 = h.this;
            DialogC9262q dialogC9262q3 = DialogC9262q.this;
            if (gVar4 == dialogC9262q3.f32826j && Collections.unmodifiableList(gVar4.f13031v).size() > 0) {
                for (C3832m.g gVar5 : Collections.unmodifiableList(gVar4.f13031v)) {
                    if (!dialogC9262q3.f32830l.contains(gVar5)) {
                        gVar4 = gVar5;
                        break;
                    }
                }
            }
            gVar3.m13087s(gVar4);
            Drawable drawableM13090x = hVar2.m13090x(gVar4);
            ImageView imageView2 = gVar3.f32893z;
            imageView2.setImageDrawable(drawableM13090x);
            gVar3.f32885B.setText(gVar4.f13013d);
            CheckBox checkBox = gVar3.f32887D;
            checkBox.setVisibility(0);
            boolean zM13093u = gVar3.m13093u(gVar4);
            boolean z11 = !dialogC9262q3.f32842y.contains(gVar4) && (!gVar3.m13093u(gVar4) || Collections.unmodifiableList(dialogC9262q3.f32826j.f13031v).size() >= 2) && !(gVar3.m13093u(gVar4) && ((dVarM5899a = dialogC9262q3.f32826j.m5899a()) == null || (aVar = (AbstractC3828i.b.a) dVarM5899a.f12993x.get(gVar4.f13012c)) == null || !aVar.f12967c));
            checkBox.setChecked(zM13093u);
            gVar3.f32884A.setVisibility(4);
            imageView2.setVisibility(0);
            View view3 = gVar3.f32892y;
            view3.setEnabled(z11);
            checkBox.setEnabled(z11);
            gVar3.f32852v.setEnabled(z11 || zM13093u);
            if (!z11 && !zM13093u) {
                z10 = false;
            }
            gVar3.f32853w.setEnabled(z10);
            g.a aVar2 = gVar3.f32890G;
            view3.setOnClickListener(aVar2);
            checkBox.setOnClickListener(aVar2);
            if (zM13093u && !gVar3.f32851u.m5902e()) {
                i12 = gVar3.f32889F;
            }
            RelativeLayout relativeLayout = gVar3.f32886C;
            ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
            layoutParams2.height = i12;
            relativeLayout.setLayoutParams(layoutParams2);
            float f11 = gVar3.f32888E;
            view3.setAlpha((z11 || zM13093u) ? 1.0f : f11);
            if (!z11 && zM13093u) {
                f10 = f11;
            }
            checkBox.setAlpha(f10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: n */
        public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
            LayoutInflater layoutInflater = this.f32858e;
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

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: s */
        public final void mo201s(RecyclerView.AbstractC9399D abstractC9399D) {
            DialogC9262q.this.f32811X.values().remove(abstractC9399D);
        }

        /* JADX INFO: renamed from: w */
        public final void m13089w(View view, int i10) {
            a aVar = new a(view, i10, view.getLayoutParams().height);
            aVar.setAnimationListener(new b());
            aVar.setDuration(this.f32864k);
            aVar.setInterpolator(this.f32865l);
            view.startAnimation(aVar);
        }

        /* JADX INFO: renamed from: x */
        public final Drawable m13090x(C3832m.g gVar) {
            Uri uri = gVar.f13015f;
            if (uri != null) {
                try {
                    Drawable drawableCreateFromStream = Drawable.createFromStream(DialogC9262q.this.f32803H.getContentResolver().openInputStream(uri), null);
                    if (drawableCreateFromStream != null) {
                        return drawableCreateFromStream;
                    }
                } catch (IOException unused) {
                    uri.toString();
                }
            }
            int i10 = gVar.f13023n;
            if (i10 == 1) {
                return this.f32860g;
            }
            if (i10 != 2) {
                return gVar.m5902e() ? this.f32862i : this.f32859f;
            }
            return this.f32861h;
        }

        /* JADX INFO: renamed from: y */
        public final void m13091y() {
            DialogC9262q dialogC9262q = DialogC9262q.this;
            ArrayList arrayList = dialogC9262q.f32842y;
            arrayList.clear();
            ArrayList arrayList2 = dialogC9262q.f32830l;
            ArrayList arrayList3 = new ArrayList();
            C3832m.d dVarM5899a = dialogC9262q.f32826j.m5899a();
            if (dVarM5899a != null) {
                C3832m.f fVar = dialogC9262q.f32826j.f13010a;
                fVar.getClass();
                C3832m.m5878b();
                for (C3832m.g gVar : Collections.unmodifiableList(fVar.f13006b)) {
                    if (dVarM5899a.m5894o(gVar)) {
                        arrayList3.add(gVar);
                    }
                }
            }
            HashSet hashSet = new HashSet(arrayList2);
            hashSet.removeAll(arrayList3);
            arrayList.addAll(hashSet);
            m13533g();
        }

        /* JADX INFO: renamed from: z */
        public final void m13092z() {
            ArrayList<f> arrayList = this.f32857d;
            arrayList.clear();
            DialogC9262q dialogC9262q = DialogC9262q.this;
            this.f32863j = new f(dialogC9262q.f32826j, 1);
            ArrayList arrayList2 = dialogC9262q.f32828k;
            if (arrayList2.isEmpty()) {
                arrayList.add(new f(dialogC9262q.f32826j, 3));
            } else {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new f((C3832m.g) it.next(), 3));
                }
            }
            ArrayList<C3832m.g> arrayList3 = dialogC9262q.f32830l;
            boolean z10 = false;
            if (!arrayList3.isEmpty()) {
                boolean z11 = false;
                for (C3832m.g gVar : arrayList3) {
                    if (!arrayList2.contains(gVar)) {
                        if (!z11) {
                            dialogC9262q.f32826j.getClass();
                            AbstractC3828i.b bVarM5898b = C3832m.g.m5898b();
                            String strMo5866j = bVarM5898b != null ? bVarM5898b.mo5866j() : null;
                            if (TextUtils.isEmpty(strMo5866j)) {
                                strMo5866j = dialogC9262q.f32803H.getString(R.string.mr_dialog_groupable_header);
                            }
                            arrayList.add(new f(strMo5866j, 2));
                            z11 = true;
                        }
                        arrayList.add(new f(gVar, 3));
                    }
                }
            }
            ArrayList<C3832m.g> arrayList4 = dialogC9262q.f32841x;
            if (!arrayList4.isEmpty()) {
                for (C3832m.g gVar2 : arrayList4) {
                    C3832m.g gVar3 = dialogC9262q.f32826j;
                    if (gVar3 != gVar2) {
                        if (!z10) {
                            gVar3.getClass();
                            AbstractC3828i.b bVarM5898b2 = C3832m.g.m5898b();
                            String strMo5867k = bVarM5898b2 != null ? bVarM5898b2.mo5867k() : null;
                            if (TextUtils.isEmpty(strMo5867k)) {
                                strMo5867k = dialogC9262q.f32803H.getString(R.string.mr_dialog_transferable_header);
                            }
                            arrayList.add(new f(strMo5867k, 2));
                            z10 = true;
                        }
                        arrayList.add(new f(gVar2, 4));
                    }
                }
            }
            m13091y();
        }

        /* JADX INFO: renamed from: androidx.mediarouter.app.q$h$b */
        /* JADX INFO: compiled from: MusicApp */
        public class b implements Animation.AnimationListener {
            public b() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                DialogC9262q dialogC9262q = DialogC9262q.this;
                dialogC9262q.f32814a0 = false;
                dialogC9262q.m13085n();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                DialogC9262q.this.f32814a0 = true;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }
        }
    }
}
