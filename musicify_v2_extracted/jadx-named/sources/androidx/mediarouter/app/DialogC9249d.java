package androidx.mediarouter.app;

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
import p041Bj.C0433a;
import p145Gf.ViewOnClickListenerC1696x;
import p278N4.C3831l;
import p278N4.C3832m;
import p722k.DialogC19623r;

/* JADX INFO: renamed from: androidx.mediarouter.app.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class DialogC9249d extends DialogC19623r {

    /* JADX INFO: renamed from: H */
    public TextView f32650H;

    /* JADX INFO: renamed from: L */
    public LinearLayout f32651L;

    /* JADX INFO: renamed from: M */
    public Button f32652M;

    /* JADX INFO: renamed from: Q */
    public ProgressBar f32653Q;

    /* JADX INFO: renamed from: T */
    public ListView f32654T;

    /* JADX INFO: renamed from: U */
    public c f32655U;

    /* JADX INFO: renamed from: V */
    public final e f32656V;

    /* JADX INFO: renamed from: W */
    public boolean f32657W;

    /* JADX INFO: renamed from: X */
    public long f32658X;

    /* JADX INFO: renamed from: Y */
    public final a f32659Y;

    /* JADX INFO: renamed from: f */
    public final C3832m f32660f;

    /* JADX INFO: renamed from: g */
    public final b f32661g;

    /* JADX INFO: renamed from: h */
    public C3831l f32662h;

    /* JADX INFO: renamed from: j */
    public ArrayList<C3832m.g> f32663j;

    /* JADX INFO: renamed from: k */
    public TextView f32664k;

    /* JADX INFO: renamed from: l */
    public TextView f32665l;

    /* JADX INFO: renamed from: x */
    public RelativeLayout f32666x;

    /* JADX INFO: renamed from: y */
    public TextView f32667y;

    /* JADX INFO: renamed from: androidx.mediarouter.app.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            DialogC9249d dialogC9249d = DialogC9249d.this;
            if (i10 == 1) {
                dialogC9249d.m13054e((List) message.obj);
                return;
            }
            if (i10 == 2) {
                if (dialogC9249d.f32663j.isEmpty()) {
                    dialogC9249d.m13057i(2);
                    a aVar = dialogC9249d.f32659Y;
                    aVar.removeMessages(2);
                    aVar.removeMessages(3);
                    aVar.sendMessageDelayed(aVar.obtainMessage(3), 15000L);
                    return;
                }
                return;
            }
            if (i10 == 3 && dialogC9249d.f32663j.isEmpty()) {
                dialogC9249d.m13057i(3);
                a aVar2 = dialogC9249d.f32659Y;
                aVar2.removeMessages(2);
                aVar2.removeMessages(3);
                aVar2.removeMessages(1);
                dialogC9249d.f32660f.m5890j(dialogC9249d.f32661g);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends C3832m.a {
        public b() {
        }

        @Override // p278N4.C3832m.a
        public final void onRouteAdded(C3832m c3832m, C3832m.g gVar) {
            DialogC9249d.this.m13055f();
        }

        @Override // p278N4.C3832m.a
        public final void onRouteChanged(C3832m c3832m, C3832m.g gVar) {
            DialogC9249d.this.m13055f();
        }

        @Override // p278N4.C3832m.a
        public final void onRouteRemoved(C3832m c3832m, C3832m.g gVar) {
            DialogC9249d.this.m13055f();
        }

        @Override // p278N4.C3832m.a
        public final void onRouteSelected(C3832m c3832m, C3832m.g gVar) {
            DialogC9249d.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends ArrayAdapter<C3832m.g> implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a */
        public final LayoutInflater f32670a;

        /* JADX INFO: renamed from: b */
        public final Drawable f32671b;

        /* JADX INFO: renamed from: c */
        public final Drawable f32672c;

        /* JADX INFO: renamed from: d */
        public final Drawable f32673d;

        /* JADX INFO: renamed from: e */
        public final Drawable f32674e;

        public c(Context context, ArrayList arrayList) {
            super(context, 0, arrayList);
            this.f32670a = LayoutInflater.from(context);
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.mediaRouteDefaultIconDrawable, R.attr.mediaRouteTvIconDrawable, R.attr.mediaRouteSpeakerIconDrawable, R.attr.mediaRouteSpeakerGroupIconDrawable});
            this.f32671b = C0433a.m810f(context, typedArrayObtainStyledAttributes.getResourceId(0, 0));
            this.f32672c = C0433a.m810f(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
            this.f32673d = C0433a.m810f(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
            this.f32674e = C0433a.m810f(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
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
                view = this.f32670a.inflate(R.layout.mr_chooser_list_item, viewGroup, false);
            }
            C3832m.g item = getItem(i10);
            TextView textView = (TextView) view.findViewById(R.id.mr_chooser_route_name);
            TextView textView2 = (TextView) view.findViewById(R.id.mr_chooser_route_desc);
            textView.setText(item.f13013d);
            String str = item.f13014e;
            int i12 = item.f13018i;
            if ((i12 == 2 || i12 == 1) && !TextUtils.isEmpty(str)) {
                textView.setGravity(80);
                textView2.setVisibility(0);
                textView2.setText(str);
            } else {
                textView.setGravity(16);
                textView2.setVisibility(8);
                textView2.setText("");
            }
            view.setEnabled(item.f13016g);
            ImageView imageView = (ImageView) view.findViewById(R.id.mr_chooser_route_icon);
            if (imageView != null) {
                Uri uri = item.f13015f;
                if (uri != null) {
                    try {
                        drawableCreateFromStream = Drawable.createFromStream(getContext().getContentResolver().openInputStream(uri), null);
                        if (drawableCreateFromStream == null) {
                            i11 = item.f13023n;
                            if (i11 != 1) {
                                drawable = this.f32672c;
                            } else if (i11 != 2) {
                                drawable = this.f32673d;
                            } else if (item.m5902e()) {
                                drawable = this.f32674e;
                            } else {
                                drawable = this.f32671b;
                            }
                            drawableCreateFromStream = drawable;
                        }
                    } catch (IOException unused) {
                        uri.toString();
                    }
                } else {
                    i11 = item.f13023n;
                    if (i11 != 1) {
                        drawable = this.f32672c;
                    } else if (i11 != 2) {
                        drawable = this.f32673d;
                    } else if (item.m5902e()) {
                        drawable = this.f32674e;
                    } else {
                        drawable = this.f32671b;
                    }
                    drawableCreateFromStream = drawable;
                }
                imageView.setImageDrawable(drawableCreateFromStream);
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public final boolean isEnabled(int i10) {
            return getItem(i10).f13016g;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            C3832m.g item = getItem(i10);
            ImageView imageView = (ImageView) view.findViewById(R.id.mr_chooser_route_icon);
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.mr_chooser_route_progress_bar);
            if (imageView != null && progressBar != null) {
                imageView.setVisibility(8);
                progressBar.setVisibility(0);
            }
            item.m5909l(true);
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.d$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements Comparator<C3832m.g> {

        /* JADX INFO: renamed from: a */
        public static final d f32675a = new d();

        @Override // java.util.Comparator
        public final int compare(C3832m.g gVar, C3832m.g gVar2) {
            return gVar.f13013d.compareToIgnoreCase(gVar2.f13013d);
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.d$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class e extends BroadcastReceiver {
        public e() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                DialogC9249d.this.dismiss();
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DialogC9249d(Context context, int i10) {
        ContextThemeWrapper contextThemeWrapperM13095a = C9264s.m13095a(i10, context, false);
        int iM13101g = C9264s.m13101g(contextThemeWrapperM13095a, R.attr.mediaRouteTheme);
        super(contextThemeWrapperM13095a, iM13101g == 0 ? C9264s.m13099e(contextThemeWrapperM13095a) : iM13101g);
        this.f32662h = C3831l.f12980c;
        this.f32659Y = new a();
        this.f32660f = C3832m.m5880d(getContext());
        this.f32661g = new b();
        this.f32656V = new e();
    }

    @Override // p722k.DialogC19623r, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        try {
            getContext().unregisterReceiver(this.f32656V);
        } catch (IllegalArgumentException unused) {
        }
        super.dismiss();
    }

    /* JADX INFO: renamed from: e */
    public final void m13054e(List<C3832m.g> list) {
        this.f32658X = SystemClock.uptimeMillis();
        this.f32663j.clear();
        this.f32663j.addAll(list);
        this.f32655U.notifyDataSetChanged();
        a aVar = this.f32659Y;
        aVar.removeMessages(3);
        aVar.removeMessages(2);
        if (!list.isEmpty()) {
            m13057i(1);
        } else {
            m13057i(0);
            aVar.sendMessageDelayed(aVar.obtainMessage(2), 5000L);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m13055f() {
        if (this.f32657W) {
            this.f32660f.getClass();
            ArrayList arrayList = new ArrayList(C3832m.m5882f());
            int size = arrayList.size();
            while (true) {
                int i10 = size - 1;
                if (size <= 0) {
                    break;
                }
                C3832m.g gVar = (C3832m.g) arrayList.get(i10);
                if (gVar.m5901d() || !gVar.f13016g || !gVar.m5905h(this.f32662h)) {
                    arrayList.remove(i10);
                }
                size = i10;
            }
            Collections.sort(arrayList, d.f32675a);
            if (SystemClock.uptimeMillis() - this.f32658X >= 300) {
                m13054e(arrayList);
                return;
            }
            a aVar = this.f32659Y;
            aVar.removeMessages(1);
            aVar.sendMessageAtTime(aVar.obtainMessage(1, arrayList), this.f32658X + 300);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m13056h(C3831l c3831l) {
        if (c3831l == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.f32662h.equals(c3831l)) {
            return;
        }
        this.f32662h = c3831l;
        if (this.f32657W) {
            C3832m c3832m = this.f32660f;
            b bVar = this.f32661g;
            c3832m.m5890j(bVar);
            c3832m.m5889a(c3831l, bVar, 1);
        }
        m13055f();
    }

    /* JADX INFO: renamed from: i */
    public final void m13057i(int i10) {
        if (i10 == 0) {
            setTitle(R.string.mr_chooser_title);
            this.f32654T.setVisibility(8);
            this.f32665l.setVisibility(0);
            this.f32653Q.setVisibility(0);
            this.f32651L.setVisibility(8);
            this.f32652M.setVisibility(8);
            this.f32650H.setVisibility(8);
            this.f32666x.setVisibility(8);
            return;
        }
        if (i10 == 1) {
            setTitle(R.string.mr_chooser_title);
            this.f32654T.setVisibility(0);
            this.f32665l.setVisibility(8);
            this.f32653Q.setVisibility(8);
            this.f32651L.setVisibility(8);
            this.f32652M.setVisibility(8);
            this.f32650H.setVisibility(8);
            this.f32666x.setVisibility(8);
            return;
        }
        if (i10 == 2) {
            setTitle(R.string.mr_chooser_title);
            this.f32654T.setVisibility(8);
            this.f32665l.setVisibility(8);
            this.f32653Q.setVisibility(0);
            this.f32651L.setVisibility(8);
            this.f32652M.setVisibility(8);
            this.f32650H.setVisibility(4);
            this.f32666x.setVisibility(0);
            return;
        }
        if (i10 != 3) {
            return;
        }
        setTitle(R.string.mr_chooser_zero_routes_found_title);
        this.f32654T.setVisibility(8);
        this.f32665l.setVisibility(8);
        this.f32653Q.setVisibility(8);
        this.f32651L.setVisibility(0);
        this.f32652M.setVisibility(0);
        this.f32650H.setVisibility(0);
        this.f32666x.setVisibility(0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f32657W = true;
        this.f32660f.m5889a(this.f32662h, this.f32661g, 1);
        m13055f();
        a aVar = this.f32659Y;
        aVar.removeMessages(2);
        aVar.removeMessages(3);
        aVar.removeMessages(1);
        aVar.sendMessageDelayed(aVar.obtainMessage(2), 5000L);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:56:0x016e  */
    @Override // p722k.DialogC19623r, p609e.DialogC18202m, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        String string;
        boolean z10;
        super.onCreate(bundle);
        setContentView(R.layout.mr_chooser_dialog);
        this.f32663j = new ArrayList<>();
        this.f32655U = new c(getContext(), this.f32663j);
        this.f32664k = (TextView) findViewById(R.id.mr_chooser_title);
        this.f32665l = (TextView) findViewById(R.id.mr_chooser_searching);
        this.f32666x = (RelativeLayout) findViewById(R.id.mr_chooser_wifi_warning_container);
        this.f32667y = (TextView) findViewById(R.id.mr_chooser_wifi_warning_description);
        this.f32650H = (TextView) findViewById(R.id.mr_chooser_wifi_learn_more);
        this.f32651L = (LinearLayout) findViewById(R.id.mr_chooser_ok_button_container);
        this.f32652M = (Button) findViewById(R.id.mr_chooser_ok_button);
        this.f32653Q = (ProgressBar) findViewById(R.id.mr_chooser_search_progress_bar);
        Context context = getContext();
        boolean z11 = false;
        if (C9246a.f32639a == null) {
            if (C9246a.m13052b(context)) {
                z10 = false;
            } else {
                PackageManager packageManager = context.getPackageManager();
                if (C9246a.f32643e == null) {
                    C9246a.f32643e = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                }
                if (C9246a.f32643e.booleanValue()) {
                    z10 = false;
                } else {
                    PackageManager packageManager2 = context.getPackageManager();
                    if (C9246a.f32644f == null) {
                        C9246a.f32644f = Boolean.valueOf(packageManager2.hasSystemFeature("android.hardware.type.automotive"));
                    }
                    if (C9246a.f32644f.booleanValue() || C9246a.m13053c(context)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
            }
            C9246a.f32639a = Boolean.valueOf(z10);
        }
        if (C9246a.f32639a.booleanValue()) {
            string = context.getString(R.string.mr_chooser_wifi_warning_description_phone);
        } else {
            if (C9246a.f32641c == null) {
                SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
                if (sensorManager != null && sensorManager.getDefaultSensor(36) != null) {
                    z11 = true;
                }
                C9246a.f32641c = Boolean.valueOf(z11);
            }
            if (C9246a.f32641c.booleanValue()) {
                string = context.getString(R.string.mr_chooser_wifi_warning_description_phone);
            } else if (C9246a.m13052b(context) || C9246a.m13051a(context.getResources())) {
                string = context.getString(R.string.mr_chooser_wifi_warning_description_tablet);
            } else if (C9246a.m13053c(context)) {
                string = context.getString(R.string.mr_chooser_wifi_warning_description_tv);
            } else {
                PackageManager packageManager3 = context.getPackageManager();
                if (C9246a.f32643e == null) {
                    C9246a.f32643e = Boolean.valueOf(packageManager3.hasSystemFeature("android.hardware.type.watch"));
                }
                if (C9246a.f32643e.booleanValue()) {
                    string = context.getString(R.string.mr_chooser_wifi_warning_description_watch);
                } else {
                    PackageManager packageManager4 = context.getPackageManager();
                    if (C9246a.f32644f == null) {
                        C9246a.f32644f = Boolean.valueOf(packageManager4.hasSystemFeature("android.hardware.type.automotive"));
                    }
                    string = C9246a.f32644f.booleanValue() ? context.getString(R.string.mr_chooser_wifi_warning_description_car) : context.getString(R.string.mr_chooser_wifi_warning_description_unknown);
                }
            }
        }
        this.f32667y.setText(string);
        this.f32650H.setMovementMethod(LinkMovementMethod.getInstance());
        this.f32652M.setOnClickListener(new ViewOnClickListenerC1696x(this, 1));
        ListView listView = (ListView) findViewById(R.id.mr_chooser_list);
        this.f32654T = listView;
        listView.setAdapter((ListAdapter) this.f32655U);
        this.f32654T.setOnItemClickListener(this.f32655U);
        this.f32654T.setEmptyView(findViewById(android.R.id.empty));
        getWindow().setLayout(C9259n.m13073a(getContext()), -2);
        getContext().registerReceiver(this.f32656V, new IntentFilter("android.intent.action.SCREEN_OFF"));
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f32657W = false;
        this.f32660f.m5890j(this.f32661g);
        a aVar = this.f32659Y;
        aVar.removeMessages(1);
        aVar.removeMessages(2);
        aVar.removeMessages(3);
        super.onDetachedFromWindow();
    }

    @Override // p722k.DialogC19623r, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.f32664k.setText(charSequence);
    }

    @Override // p722k.DialogC19623r, android.app.Dialog
    public final void setTitle(int i10) {
        this.f32664k.setText(i10);
    }
}
