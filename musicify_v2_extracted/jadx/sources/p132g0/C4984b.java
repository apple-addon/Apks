package p132g0;

import J4.g4;
import K.C1567x;
import K.O0;
import K.Q0;
import K.R0;
import M0.s;
import M0.t;
import Nj.H;
import Pj.k;
import Sa.C2143q;
import U0.d;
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
import java.util.Collection;
import java.util.Objects;
import kotlin.Unit;
import p042bi.C3140d;
import p090e0.b;
import p090e0.c;
import p090e0.f;
import p090e0.g;
import p090e0.h;
import p172i0.i;
import p252m1.A;
import p308oi.l;

/* JADX INFO: renamed from: g0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4984b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f58392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l<v, v> f58393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.a<A> f58394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Q0 f58395d = new Q0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f58396e = new t(new C3140d(this, 5));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f58397f = new s(this, 11);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Y9.i f58398g = new Y9.i(this, 9);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ActionMode f58399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g4 f58400i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f58401j;

    /* JADX INFO: renamed from: g0.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0689b f58402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C2143q f58403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C1567x f58404c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final View f58405d;

        public a(C0689b c0689b, C2143q c2143q, C1567x c1567x, View view) {
            this.f58402a = c0689b;
            this.f58403b = c2143q;
            this.f58404c = c1567x;
            this.f58405d = view;
        }

        @Override // p132g0.v
        public final d a() {
            return (d) this.f58404c.invoke();
        }

        @Override // p132g0.v
        public final boolean b(Menu menu) {
            d(menu);
            return menu.size() > 0;
        }

        @Override // p132g0.v
        public final boolean c(Menu menu) {
            return d(menu);
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.List] */
        public final boolean d(Menu menu) {
            int i10;
            c cVar = (c) this.f58403b.invoke();
            int i11 = 0;
            if (kotlin.jvm.internal.l.c(cVar, null)) {
                return false;
            }
            menu.clear();
            ?? r10 = cVar.f57066a;
            int size = ((Collection) r10).size();
            int i12 = 0;
            int i13 = 1;
            int i14 = 1;
            while (i12 < size) {
                b bVar = (b) r10.get(i12);
                if (bVar instanceof p090e0.d) {
                    i10 = i13 + 1;
                    MenuItem menuItemAdd = menu.add(i14, i13, i13, ((p090e0.d) bVar).f57067b);
                    menuItemAdd.setShowAsAction(2);
                    final p090e0.d dVar = (p090e0.d) bVar;
                    menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: g0.a
                        @Override // android.view.MenuItem.OnMenuItemClickListener
                        public final boolean onMenuItemClick(MenuItem menuItem) {
                            dVar.f57069d.invoke(this.f58402a);
                            return true;
                        }
                    });
                } else {
                    if (bVar instanceof h) {
                        i10 = i13 + 1;
                        final Context context = this.f58405d.getContext();
                        h hVar = (h) bVar;
                        final TextClassification textClassification = hVar.f57076b;
                        int i15 = hVar.f57077c;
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
                    } else if (bVar instanceof f) {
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

        @Override // p132g0.v
        public final void onDestroyActionMode() {
            this.f58402a.close();
        }
    }

    /* JADX INFO: renamed from: g0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0689b implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Pj.c f58406a = k.a(0, 7, null);

        @Override // p090e0.g
        public final void close() {
            this.f58406a.e(Unit.f62964a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4984b(View view, l<? super v, ? extends v> lVar, p308oi.a<? extends A> aVar) {
        this.f58392a = view;
        this.f58393b = lVar;
        this.f58394c = aVar;
    }

    @Override // p172i0.i
    public final Object a(p172i0.h hVar, p150gi.i iVar) {
        C4985c c4985c = new C4985c(this, hVar, null);
        O0 o10 = O0.Default;
        Q0 q2 = this.f58395d;
        q2.getClass();
        Object objE = H.e(new R0(o10, q2, c4985c, null), iVar);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }
}
