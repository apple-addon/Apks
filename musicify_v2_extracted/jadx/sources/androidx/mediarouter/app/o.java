package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends p212k.r {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public N4.m.g f32282H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final long f32283L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public long f32284M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final a f32285Q;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N4.m f32286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f32287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f32288h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public N4.l f32289j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f32290k;
    public d l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public RecyclerView f32291x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f32292y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            List list = (List) message.obj;
            o oVar = o.this;
            oVar.getClass();
            oVar.f32284M = SystemClock.uptimeMillis();
            oVar.f32290k.clear();
            oVar.f32290k.addAll(list);
            oVar.l.w();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            o.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends N4.m.a {
        public c() {
        }

        @Override // N4.m.a
        public final void onRouteAdded(N4.m mVar, N4.m.g gVar) {
            o.this.e();
        }

        @Override // N4.m.a
        public final void onRouteChanged(N4.m mVar, N4.m.g gVar) {
            o.this.e();
        }

        @Override // N4.m.a
        public final void onRouteRemoved(N4.m mVar, N4.m.g gVar) {
            o.this.e();
        }

        @Override // N4.m.a
        public final void onRouteSelected(N4.m mVar, N4.m.g gVar) {
            o.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d extends RecyclerView.f<RecyclerView.D> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ArrayList<b> f32296d = new ArrayList<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final LayoutInflater f32297e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Drawable f32298f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Drawable f32299g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Drawable f32300h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Drawable f32301i;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends RecyclerView.D {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public TextView f32303u;
        }

        /* JADX INFO: compiled from: MusicApp */
        public class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Object f32304a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f32305b;

            public b(Object obj) {
                this.f32304a = obj;
                if (obj instanceof String) {
                    this.f32305b = 1;
                } else {
                    if (!(obj instanceof N4.m.g)) {
                        throw new IllegalArgumentException();
                    }
                    this.f32305b = 2;
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class c extends RecyclerView.D {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public final View f32306u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public final ImageView f32307v;
            public final ProgressBar w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public final TextView f32308x;

            public c(View view) {
                super(view);
                this.f32306u = view;
                this.f32307v = (ImageView) view.findViewById(R.id.mr_picker_route_icon);
                ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_picker_route_progress_bar);
                this.w = progressBar;
                this.f32308x = (TextView) view.findViewById(R.id.mr_picker_route_name);
                s.i(o.this.f32288h, progressBar);
            }
        }

        public d() {
            this.f32297e = LayoutInflater.from(o.this.f32288h);
            Context context = o.this.f32288h;
            this.f32298f = s.d(context, R.attr.mediaRouteDefaultIconDrawable);
            this.f32299g = s.d(context, R.attr.mediaRouteTvIconDrawable);
            this.f32300h = s.d(context, R.attr.mediaRouteSpeakerIconDrawable);
            this.f32301i = s.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
            w();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int d() {
            return this.f32296d.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int f(int i10) {
            return this.f32296d.get(i10).f32305b;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0054  */
        /* JADX WARN: Code duplicated, block: B:15:0x0058 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x005a  */
        /* JADX WARN: Code duplicated, block: B:18:0x0060  */
        /* JADX WARN: Code duplicated, block: B:20:0x0064  */
        /* JADX WARN: Code duplicated, block: B:21:0x0067  */
        /* JADX WARN: Code duplicated, block: B:22:0x006a  */
        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void l(RecyclerView.D d10, int i10) {
            Drawable drawableCreateFromStream;
            int i11;
            Drawable drawable;
            int iF = f(i10);
            b bVar = this.f32296d.get(i10);
            if (iF == 1) {
                ((a) d10).f32303u.setText(bVar.f32304a.toString());
                return;
            }
            if (iF != 2) {
                return;
            }
            c cVar = (c) d10;
            N4.m.g gVar = (N4.m.g) bVar.f32304a;
            View view = cVar.f32306u;
            view.setVisibility(0);
            cVar.w.setVisibility(4);
            view.setOnClickListener(new p(cVar, gVar));
            cVar.f32308x.setText(gVar.f12854d);
            d dVar = d.this;
            dVar.getClass();
            Uri uri = gVar.f12856f;
            if (uri != null) {
                try {
                    drawableCreateFromStream = Drawable.createFromStream(o.this.f32288h.getContentResolver().openInputStream(uri), null);
                    if (drawableCreateFromStream == null) {
                        i11 = gVar.f12863n;
                        if (i11 != 1) {
                            drawable = dVar.f32299g;
                        } else if (i11 != 2) {
                            drawable = dVar.f32300h;
                        } else if (gVar.e()) {
                            drawable = dVar.f32301i;
                        } else {
                            drawable = dVar.f32298f;
                        }
                        drawableCreateFromStream = drawable;
                    }
                } catch (IOException unused) {
                    uri.toString();
                }
            } else {
                i11 = gVar.f12863n;
                if (i11 != 1) {
                    drawable = dVar.f32299g;
                } else if (i11 != 2) {
                    drawable = dVar.f32300h;
                } else if (gVar.e()) {
                    drawable = dVar.f32301i;
                } else {
                    drawable = dVar.f32298f;
                }
                drawableCreateFromStream = drawable;
            }
            cVar.f32307v.setImageDrawable(drawableCreateFromStream);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
            LayoutInflater layoutInflater = this.f32297e;
            if (i10 != 1) {
                if (i10 == 2) {
                    return new c(layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
                }
                throw new IllegalStateException();
            }
            View viewInflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
            a aVar = new a(viewInflate);
            aVar.f32303u = (TextView) viewInflate.findViewById(R.id.mr_picker_header_name);
            return aVar;
        }

        public final void w() {
            ArrayList<b> arrayList = this.f32296d;
            arrayList.clear();
            o oVar = o.this;
            arrayList.add(new b(oVar.f32288h.getString(R.string.mr_chooser_title)));
            Iterator it = oVar.f32290k.iterator();
            while (it.hasNext()) {
                arrayList.add(new b((N4.m.g) it.next()));
            }
            g();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements Comparator<N4.m.g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f32310a = new e();

        @Override // java.util.Comparator
        public final int compare(N4.m.g gVar, N4.m.g gVar2) {
            return gVar.f12854d.compareToIgnoreCase(gVar2.f12854d);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(Context context) {
        ContextThemeWrapper contextThemeWrapperA = s.a(0, context, false);
        int iG = s.g(contextThemeWrapperA, R.attr.mediaRouteTheme);
        super(contextThemeWrapperA, iG == 0 ? s.e(contextThemeWrapperA) : iG);
        this.f32289j = N4.l.f12822c;
        this.f32285Q = new a();
        Context context2 = getContext();
        this.f32286f = N4.m.d(context2);
        this.f32287g = new c();
        this.f32288h = context2;
        this.f32283L = context2.getResources().getInteger(R.integer.mr_update_routes_delay_ms);
    }

    public final void e() {
        if (this.f32282H == null && this.f32292y) {
            this.f32286f.getClass();
            ArrayList arrayList = new ArrayList(N4.m.f());
            int size = arrayList.size();
            while (true) {
                int i10 = size - 1;
                if (size <= 0) {
                    break;
                }
                N4.m.g gVar = (N4.m.g) arrayList.get(i10);
                if (gVar.d() || !gVar.f12857g || !gVar.h(this.f32289j)) {
                    arrayList.remove(i10);
                }
                size = i10;
            }
            Collections.sort(arrayList, e.f32310a);
            long jUptimeMillis = SystemClock.uptimeMillis() - this.f32284M;
            long j10 = this.f32283L;
            if (jUptimeMillis < j10) {
                a aVar = this.f32285Q;
                aVar.removeMessages(1);
                aVar.sendMessageAtTime(aVar.obtainMessage(1, arrayList), this.f32284M + j10);
            } else {
                this.f32284M = SystemClock.uptimeMillis();
                this.f32290k.clear();
                this.f32290k.addAll(arrayList);
                this.l.w();
            }
        }
    }

    public final void f(N4.l lVar) {
        if (lVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.f32289j.equals(lVar)) {
            return;
        }
        this.f32289j = lVar;
        if (this.f32292y) {
            N4.m mVar = this.f32286f;
            c cVar = this.f32287g;
            mVar.j(cVar);
            mVar.a(lVar, cVar, 1);
        }
        e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f32292y = true;
        this.f32286f.a(this.f32289j, this.f32287g, 1);
        e();
    }

    @Override // p212k.r, p089e.m, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_picker_dialog);
        Context context = this.f32288h;
        getWindow().getDecorView().setBackgroundColor(context.getColor(s.h(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        this.f32290k = new ArrayList();
        ((ImageButton) findViewById(R.id.mr_picker_close_button)).setOnClickListener(new b());
        this.l = new d();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_picker_list);
        this.f32291x = recyclerView;
        recyclerView.setAdapter(this.l);
        this.f32291x.setLayoutManager(new LinearLayoutManager(1));
        Context context2 = this.f32288h;
        getWindow().setLayout(!context2.getResources().getBoolean(R.bool.is_tablet) ? -1 : n.a(context2), context2.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f32292y = false;
        this.f32286f.j(this.f32287g);
        this.f32285Q.removeMessages(1);
    }
}
