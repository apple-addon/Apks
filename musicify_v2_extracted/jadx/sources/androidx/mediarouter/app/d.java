package androidx.mediarouter.app;

import Gf.x;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.apple.android.music.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends p212k.r {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public TextView f32165H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public LinearLayout f32166L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Button f32167M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public ProgressBar f32168Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public ListView f32169T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public c f32170U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final e f32171V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f32172W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f32173X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final a f32174Y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N4.m f32175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f32176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public N4.l f32177h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<N4.m.g> f32178j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f32179k;
    public TextView l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public RelativeLayout f32180x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TextView f32181y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            d dVar = d.this;
            if (i10 == 1) {
                dVar.e((List) message.obj);
                return;
            }
            if (i10 == 2) {
                if (dVar.f32178j.isEmpty()) {
                    dVar.i(2);
                    a aVar = dVar.f32174Y;
                    aVar.removeMessages(2);
                    aVar.removeMessages(3);
                    aVar.sendMessageDelayed(aVar.obtainMessage(3), 15000L);
                    return;
                }
                return;
            }
            if (i10 == 3 && dVar.f32178j.isEmpty()) {
                dVar.i(3);
                a aVar2 = dVar.f32174Y;
                aVar2.removeMessages(2);
                aVar2.removeMessages(3);
                aVar2.removeMessages(1);
                dVar.f32175f.j(dVar.f32176g);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends N4.m.a {
        public b() {
        }

        @Override // N4.m.a
        public final void onRouteAdded(N4.m mVar, N4.m.g gVar) {
            d.this.f();
        }

        @Override // N4.m.a
        public final void onRouteChanged(N4.m mVar, N4.m.g gVar) {
            d.this.f();
        }

        @Override // N4.m.a
        public final void onRouteRemoved(N4.m mVar, N4.m.g gVar) {
            d.this.f();
        }

        @Override // N4.m.a
        public final void onRouteSelected(N4.m mVar, N4.m.g gVar) {
            d.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends ArrayAdapter<N4.m.g> implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LayoutInflater f32184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Drawable f32185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Drawable f32186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Drawable f32187d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Drawable f32188e;

        public c(Context context, ArrayList arrayList) {
            super(context, 0, arrayList);
            this.f32184a = LayoutInflater.from(context);
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.mediaRouteDefaultIconDrawable, R.attr.mediaRouteTvIconDrawable, R.attr.mediaRouteSpeakerIconDrawable, R.attr.mediaRouteSpeakerGroupIconDrawable});
            this.f32185b = Bj.a.f(context, typedArrayObtainStyledAttributes.getResourceId(0, 0));
            this.f32186c = Bj.a.f(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
            this.f32187d = Bj.a.f(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
            this.f32188e = Bj.a.f(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public final boolean areAllItemsEnabled() {
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x007f  */
        /* JADX WARN: Code duplicated, block: B:22:0x0083 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:23:0x0085  */
        /* JADX WARN: Code duplicated, block: B:25:0x008b  */
        /* JADX WARN: Code duplicated, block: B:27:0x008f  */
        /* JADX WARN: Code duplicated, block: B:28:0x0092  */
        /* JADX WARN: Code duplicated, block: B:29:0x0095  */
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            Drawable drawableCreateFromStream;
            int i11;
            Drawable drawable;
            if (view == null) {
                view = this.f32184a.inflate(R.layout.mr_chooser_list_item, viewGroup, false);
            }
            N4.m.g item = getItem(i10);
            TextView textView = (TextView) view.findViewById(R.id.mr_chooser_route_name);
            TextView textView2 = (TextView) view.findViewById(R.id.mr_chooser_route_desc);
            textView.setText(item.f12854d);
            String str = item.f12855e;
            int i12 = item.f12859i;
            if ((i12 == 2 || i12 == 1) && !TextUtils.isEmpty(str)) {
                textView.setGravity(80);
                textView2.setVisibility(0);
                textView2.setText(str);
            } else {
                textView.setGravity(16);
                textView2.setVisibility(8);
                textView2.setText("");
            }
            view.setEnabled(item.f12857g);
            ImageView imageView = (ImageView) view.findViewById(R.id.mr_chooser_route_icon);
            if (imageView != null) {
                Uri uri = item.f12856f;
                if (uri != null) {
                    try {
                        drawableCreateFromStream = Drawable.createFromStream(getContext().getContentResolver().openInputStream(uri), null);
                        if (drawableCreateFromStream == null) {
                            i11 = item.f12863n;
                            if (i11 != 1) {
                                drawable = this.f32186c;
                            } else if (i11 != 2) {
                                drawable = this.f32187d;
                            } else if (item.e()) {
                                drawable = this.f32188e;
                            } else {
                                drawable = this.f32185b;
                            }
                            drawableCreateFromStream = drawable;
                        }
                    } catch (IOException unused) {
                        uri.toString();
                    }
                } else {
                    i11 = item.f12863n;
                    if (i11 != 1) {
                        drawable = this.f32186c;
                    } else if (i11 != 2) {
                        drawable = this.f32187d;
                    } else if (item.e()) {
                        drawable = this.f32188e;
                    } else {
                        drawable = this.f32185b;
                    }
                    drawableCreateFromStream = drawable;
                }
                imageView.setImageDrawable(drawableCreateFromStream);
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public final boolean isEnabled(int i10) {
            return getItem(i10).f12857g;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            N4.m.g item = getItem(i10);
            ImageView imageView = (ImageView) view.findViewById(R.id.mr_chooser_route_icon);
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_chooser_route_progress_bar);
            if (imageView != null && progressBar != null) {
                imageView.setVisibility(8);
                progressBar.setVisibility(0);
            }
            item.l(true);
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0379d implements Comparator<N4.m.g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0379d f32189a = new C0379d();

        @Override // java.util.Comparator
        public final int compare(N4.m.g gVar, N4.m.g gVar2) {
            return gVar.f12854d.compareToIgnoreCase(gVar2.f12854d);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e extends BroadcastReceiver {
        public e() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                d.this.dismiss();
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(Context context, int i10) {
        ContextThemeWrapper contextThemeWrapperA = s.a(i10, context, false);
        int iG = s.g(contextThemeWrapperA, R.attr.mediaRouteTheme);
        super(contextThemeWrapperA, iG == 0 ? s.e(contextThemeWrapperA) : iG);
        this.f32177h = N4.l.f12822c;
        this.f32174Y = new a();
        this.f32175f = N4.m.d(getContext());
        this.f32176g = new b();
        this.f32171V = new e();
    }

    @Override // p212k.r, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        try {
            getContext().unregisterReceiver(this.f32171V);
        } catch (IllegalArgumentException unused) {
        }
        super.dismiss();
    }

    public final void e(List<N4.m.g> list) {
        this.f32173X = SystemClock.uptimeMillis();
        this.f32178j.clear();
        this.f32178j.addAll(list);
        this.f32170U.notifyDataSetChanged();
        a aVar = this.f32174Y;
        aVar.removeMessages(3);
        aVar.removeMessages(2);
        if (!list.isEmpty()) {
            i(1);
        } else {
            i(0);
            aVar.sendMessageDelayed(aVar.obtainMessage(2), 5000L);
        }
    }

    public final void f() {
        if (this.f32172W) {
            this.f32175f.getClass();
            ArrayList arrayList = new ArrayList(N4.m.f());
            int size = arrayList.size();
            while (true) {
                int i10 = size - 1;
                if (size <= 0) {
                    break;
                }
                N4.m.g gVar = (N4.m.g) arrayList.get(i10);
                if (gVar.d() || !gVar.f12857g || !gVar.h(this.f32177h)) {
                    arrayList.remove(i10);
                }
                size = i10;
            }
            Collections.sort(arrayList, C0379d.f32189a);
            if (SystemClock.uptimeMillis() - this.f32173X >= 300) {
                e(arrayList);
                return;
            }
            a aVar = this.f32174Y;
            aVar.removeMessages(1);
            aVar.sendMessageAtTime(aVar.obtainMessage(1, arrayList), this.f32173X + 300);
        }
    }

    public final void h(N4.l lVar) {
        if (lVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.f32177h.equals(lVar)) {
            return;
        }
        this.f32177h = lVar;
        if (this.f32172W) {
            N4.m mVar = this.f32175f;
            b bVar = this.f32176g;
            mVar.j(bVar);
            mVar.a(lVar, bVar, 1);
        }
        f();
    }

    public final void i(int i10) {
        if (i10 == 0) {
            setTitle(R.string.mr_chooser_title);
            this.f32169T.setVisibility(8);
            this.l.setVisibility(0);
            this.f32168Q.setVisibility(0);
            this.f32166L.setVisibility(8);
            this.f32167M.setVisibility(8);
            this.f32165H.setVisibility(8);
            this.f32180x.setVisibility(8);
            return;
        }
        if (i10 == 1) {
            setTitle(R.string.mr_chooser_title);
            this.f32169T.setVisibility(0);
            this.l.setVisibility(8);
            this.f32168Q.setVisibility(8);
            this.f32166L.setVisibility(8);
            this.f32167M.setVisibility(8);
            this.f32165H.setVisibility(8);
            this.f32180x.setVisibility(8);
            return;
        }
        if (i10 == 2) {
            setTitle(R.string.mr_chooser_title);
            this.f32169T.setVisibility(8);
            this.l.setVisibility(8);
            this.f32168Q.setVisibility(0);
            this.f32166L.setVisibility(8);
            this.f32167M.setVisibility(8);
            this.f32165H.setVisibility(4);
            this.f32180x.setVisibility(0);
            return;
        }
        if (i10 != 3) {
            return;
        }
        setTitle(R.string.mr_chooser_zero_routes_found_title);
        this.f32169T.setVisibility(8);
        this.l.setVisibility(8);
        this.f32168Q.setVisibility(8);
        this.f32166L.setVisibility(0);
        this.f32167M.setVisibility(0);
        this.f32165H.setVisibility(0);
        this.f32180x.setVisibility(0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f32172W = true;
        this.f32175f.a(this.f32177h, this.f32176g, 1);
        f();
        a aVar = this.f32174Y;
        aVar.removeMessages(2);
        aVar.removeMessages(3);
        aVar.removeMessages(1);
        aVar.sendMessageDelayed(aVar.obtainMessage(2), 5000L);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:56:0x016e  */
    @Override // p212k.r, p089e.m, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        String string;
        boolean z10;
        super.onCreate(bundle);
        setContentView(R.layout.mr_chooser_dialog);
        this.f32178j = new ArrayList<>();
        this.f32170U = new c(getContext(), this.f32178j);
        this.f32179k = (TextView) findViewById(R.id.mr_chooser_title);
        this.l = (TextView) findViewById(R.id.mr_chooser_searching);
        this.f32180x = (RelativeLayout) findViewById(R.id.mr_chooser_wifi_warning_container);
        this.f32181y = (TextView) findViewById(R.id.mr_chooser_wifi_warning_description);
        this.f32165H = (TextView) findViewById(R.id.mr_chooser_wifi_learn_more);
        this.f32166L = (LinearLayout) findViewById(R.id.mr_chooser_ok_button_container);
        this.f32167M = (Button) findViewById(R.id.mr_chooser_ok_button);
        this.f32168Q = (ProgressBar) findViewById(R.id.mr_chooser_search_progress_bar);
        Context context = getContext();
        boolean z11 = false;
        if (androidx.mediarouter.app.a.f32154a == null) {
            if (androidx.mediarouter.app.a.b(context)) {
                z10 = false;
            } else {
                PackageManager packageManager = context.getPackageManager();
                if (androidx.mediarouter.app.a.f32158e == null) {
                    androidx.mediarouter.app.a.f32158e = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                }
                if (androidx.mediarouter.app.a.f32158e.booleanValue()) {
                    z10 = false;
                } else {
                    PackageManager packageManager2 = context.getPackageManager();
                    if (androidx.mediarouter.app.a.f32159f == null) {
                        androidx.mediarouter.app.a.f32159f = Boolean.valueOf(packageManager2.hasSystemFeature("android.hardware.type.automotive"));
                    }
                    if (androidx.mediarouter.app.a.f32159f.booleanValue() || androidx.mediarouter.app.a.c(context)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
            }
            androidx.mediarouter.app.a.f32154a = Boolean.valueOf(z10);
        }
        if (androidx.mediarouter.app.a.f32154a.booleanValue()) {
            string = context.getString(R.string.mr_chooser_wifi_warning_description_phone);
        } else {
            if (androidx.mediarouter.app.a.f32156c == null) {
                SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
                if (sensorManager != null && sensorManager.getDefaultSensor(36) != null) {
                    z11 = true;
                }
                androidx.mediarouter.app.a.f32156c = Boolean.valueOf(z11);
            }
            if (androidx.mediarouter.app.a.f32156c.booleanValue()) {
                string = context.getString(R.string.mr_chooser_wifi_warning_description_phone);
            } else if (androidx.mediarouter.app.a.b(context) || androidx.mediarouter.app.a.a(context.getResources())) {
                string = context.getString(R.string.mr_chooser_wifi_warning_description_tablet);
            } else if (androidx.mediarouter.app.a.c(context)) {
                string = context.getString(R.string.mr_chooser_wifi_warning_description_tv);
            } else {
                PackageManager packageManager3 = context.getPackageManager();
                if (androidx.mediarouter.app.a.f32158e == null) {
                    androidx.mediarouter.app.a.f32158e = Boolean.valueOf(packageManager3.hasSystemFeature("android.hardware.type.watch"));
                }
                if (androidx.mediarouter.app.a.f32158e.booleanValue()) {
                    string = context.getString(R.string.mr_chooser_wifi_warning_description_watch);
                } else {
                    PackageManager packageManager4 = context.getPackageManager();
                    if (androidx.mediarouter.app.a.f32159f == null) {
                        androidx.mediarouter.app.a.f32159f = Boolean.valueOf(packageManager4.hasSystemFeature("android.hardware.type.automotive"));
                    }
                    string = androidx.mediarouter.app.a.f32159f.booleanValue() ? context.getString(R.string.mr_chooser_wifi_warning_description_car) : context.getString(R.string.mr_chooser_wifi_warning_description_unknown);
                }
            }
        }
        this.f32181y.setText(string);
        this.f32165H.setMovementMethod(LinkMovementMethod.getInstance());
        this.f32167M.setOnClickListener(new x(this, 1));
        ListView listView = (ListView) findViewById(R.id.mr_chooser_list);
        this.f32169T = listView;
        listView.setAdapter((ListAdapter) this.f32170U);
        this.f32169T.setOnItemClickListener(this.f32170U);
        this.f32169T.setEmptyView(findViewById(android.R.id.empty));
        getWindow().setLayout(n.a(getContext()), -2);
        getContext().registerReceiver(this.f32171V, new IntentFilter("android.intent.action.SCREEN_OFF"));
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f32172W = false;
        this.f32175f.j(this.f32176g);
        a aVar = this.f32174Y;
        aVar.removeMessages(1);
        aVar.removeMessages(2);
        aVar.removeMessages(3);
        super.onDetachedFromWindow();
    }

    @Override // p212k.r, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.f32179k.setText(charSequence);
    }

    @Override // p212k.r, android.app.Dialog
    public final void setTitle(int i10) {
        this.f32179k.setText(i10);
    }
}
