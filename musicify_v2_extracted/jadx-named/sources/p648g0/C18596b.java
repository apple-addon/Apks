package p648g0;

import android.R;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.os.Build;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.textclassifier.TextClassification;
import bi.C10065d;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import java.util.Collection;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p196J4.RunnableC2709g4;
import p212K.C2974Q0;
import p212K.C2975R0;
import p212K.C3061x;
import p212K.EnumC2970O0;
import p253M0.C3586s;
import p253M0.C3587t;
import p292Nj.C4054H;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p388Sa.C5812q;
import p419U0.C6544d;
import p507Y9.C7958i;
import p610e0.AbstractC18217b;
import p610e0.C18218c;
import p610e0.C18219d;
import p610e0.C18221f;
import p610e0.C18223h;
import p610e0.InterfaceC18222g;
import p682i0.InterfaceC19036h;
import p682i0.InterfaceC19037i;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: g0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18596b implements InterfaceC19037i {

    /* JADX INFO: renamed from: a */
    public final View f59943a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<InterfaceC18616v, InterfaceC18616v> f59944b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21222a<InterfaceC20458A> f59945c;

    /* JADX INFO: renamed from: d */
    public final C2974Q0 f59946d = new C2974Q0();

    /* JADX INFO: renamed from: e */
    public final C3587t f59947e = new C3587t(new C10065d(this, 5));

    /* JADX INFO: renamed from: f */
    public final C3586s f59948f = new C3586s(this, 11);

    /* JADX INFO: renamed from: g */
    public final C7958i f59949g = new C7958i(this, 9);

    /* JADX INFO: renamed from: h */
    public ActionMode f59950h;

    /* JADX INFO: renamed from: i */
    public RunnableC2709g4 f59951i;

    /* JADX INFO: renamed from: j */
    public Runnable f59952j;

    /* JADX INFO: renamed from: g0.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC18616v {

        /* JADX INFO: renamed from: a */
        public final b f59953a;

        /* JADX INFO: renamed from: b */
        public final C5812q f59954b;

        /* JADX INFO: renamed from: c */
        public final C3061x f59955c;

        /* JADX INFO: renamed from: d */
        public final View f59956d;

        public a(b bVar, C5812q c5812q, C3061x c3061x, View view) {
            this.f59953a = bVar;
            this.f59954b = c5812q;
            this.f59955c = c3061x;
            this.f59956d = view;
        }

        @Override // p648g0.InterfaceC18616v
        /* JADX INFO: renamed from: a */
        public final C6544d mo24729a() {
            return (C6544d) this.f59955c.invoke();
        }

        @Override // p648g0.InterfaceC18616v
        /* JADX INFO: renamed from: b */
        public final boolean mo24730b(Menu menu) {
            m24732d(menu);
            return menu.size() > 0;
        }

        @Override // p648g0.InterfaceC18616v
        /* JADX INFO: renamed from: c */
        public final boolean mo24731c(Menu menu) {
            return m24732d(menu);
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.List] */
        /* JADX INFO: renamed from: d */
        public final boolean m24732d(Menu menu) {
            int i10;
            C18218c c18218c = (C18218c) this.f59954b.invoke();
            int i11 = 0;
            if (C19981l.m26521c(c18218c, null)) {
                return false;
            }
            menu.clear();
            ?? r10 = c18218c.f58579a;
            int size = ((Collection) r10).size();
            int i12 = 0;
            int i13 = 1;
            int i14 = 1;
            while (i12 < size) {
                AbstractC18217b abstractC18217b = (AbstractC18217b) r10.get(i12);
                if (abstractC18217b instanceof C18219d) {
                    i10 = i13 + 1;
                    MenuItem menuItemAdd = menu.add(i14, i13, i13, ((C18219d) abstractC18217b).f58580b);
                    menuItemAdd.setShowAsAction(2);
                    final C18219d c18219d = (C18219d) abstractC18217b;
                    menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: g0.a
                        @Override // android.view.MenuItem.OnMenuItemClickListener
                        public final boolean onMenuItemClick(MenuItem menuItem) {
                            c18219d.f58582d.invoke(this.f59953a);
                            return true;
                        }
                    });
                } else {
                    if (abstractC18217b instanceof C18223h) {
                        i10 = i13 + 1;
                        final Context context = this.f59956d.getContext();
                        C18223h c18223h = (C18223h) abstractC18217b;
                        final TextClassification textClassification = c18223h.f58589b;
                        int i15 = c18223h.f58590c;
                        if (i15 < 0) {
                            MenuItem menuItemAdd2 = menu.add(R.id.textAssist, R.id.textAssist, i13, textClassification.getLabel());
                            menuItemAdd2.setShowAsAction(2);
                            menuItemAdd2.setIcon(textClassification.getIcon());
                            menuItemAdd2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: g0.C
                                @Override // android.view.MenuItem.OnMenuItemClickListener
                                public final boolean onMenuItemClick(MenuItem menuItem) throws PendingIntent.CanceledException {
                                    TextClassification textClassification2 = textClassification;
                                    String text = textClassification2.getText();
                                    PendingIntent activity = PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification2.getIntent(), 201326592);
                                    if (Build.VERSION.SDK_INT < 34) {
                                        activity.send();
                                        return true;
                                    }
                                    try {
                                        activity.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
                                    } catch (PendingIntent.CanceledException e10) {
                                        Objects.toString(activity);
                                        e10.toString();
                                    }
                                    return true;
                                }
                            });
                        } else {
                            int i16 = i15 == 0 ? 1 : i11;
                            final RemoteAction remoteAction = textClassification.getActions().get(i15);
                            MenuItem menuItemAdd3 = menu.add(R.id.textAssist, i16 != 0 ? 16908353 : i11, i13, remoteAction.getTitle());
                            menuItemAdd3.setShowAsAction(i16 == 0 ? 0 : 2);
                            if (i16 != 0 || remoteAction.shouldShowIcon()) {
                                menuItemAdd3.setIcon(remoteAction.getIcon().loadDrawable(context));
                            }
                            menuItemAdd3.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: g0.D
                                @Override // android.view.MenuItem.OnMenuItemClickListener
                                public final boolean onMenuItemClick(MenuItem menuItem) throws PendingIntent.CanceledException {
                                    PendingIntent actionIntent = remoteAction.getActionIntent();
                                    if (Build.VERSION.SDK_INT < 34) {
                                        actionIntent.send();
                                        return true;
                                    }
                                    try {
                                        actionIntent.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
                                    } catch (PendingIntent.CanceledException e10) {
                                        Objects.toString(actionIntent);
                                        e10.toString();
                                    }
                                    return true;
                                }
                            });
                        }
                    } else if (abstractC18217b instanceof C18221f) {
                        i14++;
                    }
                    i12++;
                    i11 = 0;
                }
                i13 = i10;
                i12++;
                i11 = 0;
            }
            return true;
        }

        @Override // p648g0.InterfaceC18616v
        public final void onDestroyActionMode() {
            this.f59953a.close();
        }
    }

    /* JADX INFO: renamed from: g0.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC18222g {

        /* JADX INFO: renamed from: a */
        public final C4677c f59957a = C4685k.m6971a(0, 7, null);

        @Override // p610e0.InterfaceC18222g
        public final void close() {
            this.f59957a.mo6950e(Unit.f64582a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C18596b(View view, InterfaceC21233l<? super InterfaceC18616v, ? extends InterfaceC18616v> interfaceC21233l, InterfaceC21222a<? extends InterfaceC20458A> interfaceC21222a) {
        this.f59943a = view;
        this.f59944b = interfaceC21233l;
        this.f59945c = interfaceC21222a;
    }

    @Override // p682i0.InterfaceC19037i
    /* JADX INFO: renamed from: a */
    public final Object mo24728a(InterfaceC19036h interfaceC19036h, AbstractC18781i abstractC18781i) {
        C18597c c18597c = new C18597c(this, interfaceC19036h, null);
        EnumC2970O0 enumC2970O0 = EnumC2970O0.Default;
        C2974Q0 c2974q0 = this.f59946d;
        c2974q0.getClass();
        Object objM6146e = C4054H.m6146e(new C2975R0(enumC2970O0, c2974q0, c18597c, null), abstractC18781i);
        return objM6146e == EnumC18475a.COROUTINE_SUSPENDED ? objM6146e : Unit.f64582a;
    }
}
