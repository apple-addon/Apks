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
import p278N4.C3831l;
import p278N4.C3832m;
import p722k.DialogC19623r;

/* JADX INFO: renamed from: androidx.mediarouter.app.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class DialogC9260o extends DialogC19623r {

    /* JADX INFO: renamed from: H */
    public C3832m.g f32769H;

    /* JADX INFO: renamed from: L */
    public final long f32770L;

    /* JADX INFO: renamed from: M */
    public long f32771M;

    /* JADX INFO: renamed from: Q */
    public final a f32772Q;

    /* JADX INFO: renamed from: f */
    public final C3832m f32773f;

    /* JADX INFO: renamed from: g */
    public final c f32774g;

    /* JADX INFO: renamed from: h */
    public final Context f32775h;

    /* JADX INFO: renamed from: j */
    public C3831l f32776j;

    /* JADX INFO: renamed from: k */
    public ArrayList f32777k;

    /* JADX INFO: renamed from: l */
    public d f32778l;

    /* JADX INFO: renamed from: x */
    public RecyclerView f32779x;

    /* JADX INFO: renamed from: y */
    public boolean f32780y;

    /* JADX INFO: renamed from: androidx.mediarouter.app.o$a */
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
            DialogC9260o dialogC9260o = DialogC9260o.this;
            dialogC9260o.getClass();
            dialogC9260o.f32771M = SystemClock.uptimeMillis();
            dialogC9260o.f32777k.clear();
            dialogC9260o.f32777k.addAll(list);
            dialogC9260o.f32778l.m13076w();
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DialogC9260o.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c extends C3832m.a {
        public c() {
        }

        @Override // p278N4.C3832m.a
        public final void onRouteAdded(C3832m c3832m, C3832m.g gVar) {
            DialogC9260o.this.m13074e();
        }

        @Override // p278N4.C3832m.a
        public final void onRouteChanged(C3832m c3832m, C3832m.g gVar) {
            DialogC9260o.this.m13074e();
        }

        @Override // p278N4.C3832m.a
        public final void onRouteRemoved(C3832m c3832m, C3832m.g gVar) {
            DialogC9260o.this.m13074e();
        }

        @Override // p278N4.C3832m.a
        public final void onRouteSelected(C3832m c3832m, C3832m.g gVar) {
            DialogC9260o.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.o$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d extends RecyclerView.AbstractC9405f<RecyclerView.AbstractC9399D> {

        /* JADX INFO: renamed from: d */
        public final ArrayList<b> f32784d = new ArrayList<>();

        /* JADX INFO: renamed from: e */
        public final LayoutInflater f32785e;

        /* JADX INFO: renamed from: f */
        public final Drawable f32786f;

        /* JADX INFO: renamed from: g */
        public final Drawable f32787g;

        /* JADX INFO: renamed from: h */
        public final Drawable f32788h;

        /* JADX INFO: renamed from: i */
        public final Drawable f32789i;

        /* JADX INFO: renamed from: androidx.mediarouter.app.o$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends RecyclerView.AbstractC9399D {

            /* JADX INFO: renamed from: u */
            public TextView f32791u;
        }

        /* JADX INFO: renamed from: androidx.mediarouter.app.o$d$b */
        /* JADX INFO: compiled from: MusicApp */
        public class b {

            /* JADX INFO: renamed from: a */
            public final Object f32792a;

            /* JADX INFO: renamed from: b */
            public final int f32793b;

            public b(Object obj) {
                this.f32792a = obj;
                if (obj instanceof String) {
                    this.f32793b = 1;
                } else {
                    if (!(obj instanceof C3832m.g)) {
                        throw new IllegalArgumentException();
                    }
                    this.f32793b = 2;
                }
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.app.o$d$c */
        /* JADX INFO: compiled from: MusicApp */
        public class c extends RecyclerView.AbstractC9399D {

            /* JADX INFO: renamed from: u */
            public final View f32794u;

            /* JADX INFO: renamed from: v */
            public final ImageView f32795v;

            /* JADX INFO: renamed from: w */
            public final ProgressBar f32796w;

            /* JADX INFO: renamed from: x */
            public final TextView f32797x;

            public c(View view) {
                super(view);
                this.f32794u = view;
                this.f32795v = (ImageView) view.findViewById(R.id.mr_picker_route_icon);
                ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_picker_route_progress_bar);
                this.f32796w = progressBar;
                this.f32797x = (TextView) view.findViewById(R.id.mr_picker_route_name);
                C9264s.m13103i(DialogC9260o.this.f32775h, progressBar);
            }
        }

        public d() {
            this.f32785e = LayoutInflater.from(DialogC9260o.this.f32775h);
            Context context = DialogC9260o.this.f32775h;
            this.f32786f = C9264s.m13098d(context, R.attr.mediaRouteDefaultIconDrawable);
            this.f32787g = C9264s.m13098d(context, R.attr.mediaRouteTvIconDrawable);
            this.f32788h = C9264s.m13098d(context, R.attr.mediaRouteSpeakerIconDrawable);
            this.f32789i = C9264s.m13098d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
            m13076w();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: d */
        public final int mo8627d() {
            return this.f32784d.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: f */
        public final int mo10768f(int i10) {
            return this.f32784d.get(i10).f32793b;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0054  */
        /* JADX WARN: Code duplicated, block: B:15:0x0058 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x005a  */
        /* JADX WARN: Code duplicated, block: B:18:0x0060  */
        /* JADX WARN: Code duplicated, block: B:20:0x0064  */
        /* JADX WARN: Code duplicated, block: B:21:0x0067  */
        /* JADX WARN: Code duplicated, block: B:22:0x006a  */
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: l */
        public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
            Drawable drawableCreateFromStream;
            int i11;
            Drawable drawable;
            int iMo10768f = mo10768f(i10);
            b bVar = this.f32784d.get(i10);
            if (iMo10768f == 1) {
                ((a) abstractC9399D).f32791u.setText(bVar.f32792a.toString());
                return;
            }
            if (iMo10768f != 2) {
                return;
            }
            c cVar = (c) abstractC9399D;
            C3832m.g gVar = (C3832m.g) bVar.f32792a;
            View view = cVar.f32794u;
            view.setVisibility(0);
            cVar.f32796w.setVisibility(4);
            view.setOnClickListener(new ViewOnClickListenerC9261p(cVar, gVar));
            cVar.f32797x.setText(gVar.f13013d);
            d dVar = d.this;
            dVar.getClass();
            Uri uri = gVar.f13015f;
            if (uri != null) {
                try {
                    drawableCreateFromStream = Drawable.createFromStream(DialogC9260o.this.f32775h.getContentResolver().openInputStream(uri), null);
                    if (drawableCreateFromStream == null) {
                        i11 = gVar.f13023n;
                        if (i11 != 1) {
                            drawable = dVar.f32787g;
                        } else if (i11 != 2) {
                            drawable = dVar.f32788h;
                        } else if (gVar.m5902e()) {
                            drawable = dVar.f32789i;
                        } else {
                            drawable = dVar.f32786f;
                        }
                        drawableCreateFromStream = drawable;
                    }
                } catch (IOException unused) {
                    uri.toString();
                }
            } else {
                i11 = gVar.f13023n;
                if (i11 != 1) {
                    drawable = dVar.f32787g;
                } else if (i11 != 2) {
                    drawable = dVar.f32788h;
                } else if (gVar.m5902e()) {
                    drawable = dVar.f32789i;
                } else {
                    drawable = dVar.f32786f;
                }
                drawableCreateFromStream = drawable;
            }
            cVar.f32795v.setImageDrawable(drawableCreateFromStream);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
        /* JADX INFO: renamed from: n */
        public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
            LayoutInflater layoutInflater = this.f32785e;
            if (i10 != 1) {
                if (i10 == 2) {
                    return new c(layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
                }
                throw new IllegalStateException();
            }
            View viewInflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
            a aVar = new a(viewInflate);
            aVar.f32791u = (TextView) viewInflate.findViewById(R.id.mr_picker_header_name);
            return aVar;
        }

        /* JADX INFO: renamed from: w */
        public final void m13076w() {
            ArrayList<b> arrayList = this.f32784d;
            arrayList.clear();
            DialogC9260o dialogC9260o = DialogC9260o.this;
            arrayList.add(new b(dialogC9260o.f32775h.getString(R.string.mr_chooser_title)));
            Iterator it = dialogC9260o.f32777k.iterator();
            while (it.hasNext()) {
                arrayList.add(new b((C3832m.g) it.next()));
            }
            m13533g();
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.o$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements Comparator<C3832m.g> {

        /* JADX INFO: renamed from: a */
        public static final e f32799a = new e();

        @Override // java.util.Comparator
        public final int compare(C3832m.g gVar, C3832m.g gVar2) {
            return gVar.f13013d.compareToIgnoreCase(gVar2.f13013d);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DialogC9260o(Context context) {
        ContextThemeWrapper contextThemeWrapperM13095a = C9264s.m13095a(0, context, false);
        int iM13101g = C9264s.m13101g(contextThemeWrapperM13095a, R.attr.mediaRouteTheme);
        super(contextThemeWrapperM13095a, iM13101g == 0 ? C9264s.m13099e(contextThemeWrapperM13095a) : iM13101g);
        this.f32776j = C3831l.f12980c;
        this.f32772Q = new a();
        Context context2 = getContext();
        this.f32773f = C3832m.m5880d(context2);
        this.f32774g = new c();
        this.f32775h = context2;
        this.f32770L = context2.getResources().getInteger(R.integer.mr_update_routes_delay_ms);
    }

    /* JADX INFO: renamed from: e */
    public final void m13074e() {
        if (this.f32769H == null && this.f32780y) {
            this.f32773f.getClass();
            ArrayList arrayList = new ArrayList(C3832m.m5882f());
            int size = arrayList.size();
            while (true) {
                int i10 = size - 1;
                if (size <= 0) {
                    break;
                }
                C3832m.g gVar = (C3832m.g) arrayList.get(i10);
                if (gVar.m5901d() || !gVar.f13016g || !gVar.m5905h(this.f32776j)) {
                    arrayList.remove(i10);
                }
                size = i10;
            }
            Collections.sort(arrayList, e.f32799a);
            long jUptimeMillis = SystemClock.uptimeMillis() - this.f32771M;
            long j10 = this.f32770L;
            if (jUptimeMillis < j10) {
                a aVar = this.f32772Q;
                aVar.removeMessages(1);
                aVar.sendMessageAtTime(aVar.obtainMessage(1, arrayList), this.f32771M + j10);
            } else {
                this.f32771M = SystemClock.uptimeMillis();
                this.f32777k.clear();
                this.f32777k.addAll(arrayList);
                this.f32778l.m13076w();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m13075f(C3831l c3831l) {
        if (c3831l == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.f32776j.equals(c3831l)) {
            return;
        }
        this.f32776j = c3831l;
        if (this.f32780y) {
            C3832m c3832m = this.f32773f;
            c cVar = this.f32774g;
            c3832m.m5890j(cVar);
            c3832m.m5889a(c3831l, cVar, 1);
        }
        m13074e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f32780y = true;
        this.f32773f.m5889a(this.f32776j, this.f32774g, 1);
        m13074e();
    }

    @Override // p722k.DialogC19623r, p609e.DialogC18202m, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_picker_dialog);
        Context context = this.f32775h;
        getWindow().getDecorView().setBackgroundColor(context.getColor(C9264s.m13102h(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        this.f32777k = new ArrayList();
        ((ImageButton) findViewById(R.id.mr_picker_close_button)).setOnClickListener(new b());
        this.f32778l = new d();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_picker_list);
        this.f32779x = recyclerView;
        recyclerView.setAdapter(this.f32778l);
        this.f32779x.setLayoutManager(new LinearLayoutManager(1));
        Context context2 = this.f32775h;
        getWindow().setLayout(!context2.getResources().getBoolean(R.bool.is_tablet) ? -1 : C9259n.m13073a(context2), context2.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f32780y = false;
        this.f32773f.m5890j(this.f32774g);
        this.f32772Q.removeMessages(1);
    }
}
