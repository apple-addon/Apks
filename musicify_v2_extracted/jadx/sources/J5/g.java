package J5;

import G5.j;
import G5.n;
import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import androidx.window.layout.adapter.sidecar.SidecarCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p007a5.i;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements H5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile g f9162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ReentrantLock f9163d = new ReentrantLock();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SidecarCompat f9164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<b> f9165b = new CopyOnWriteArrayList<>();

    /* JADX INFO: compiled from: MusicApp */
    public final class a {
        public a() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Activity f9167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j f9168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public n f9169c;

        public b(Activity activity, i iVar, j jVar) {
            this.f9167a = activity;
            this.f9168b = jVar;
        }
    }

    public g(SidecarCompat sidecarCompat) {
        this.f9164a = sidecarCompat;
        if (sidecarCompat != null) {
            sidecarCompat.d(new a());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // H5.a
    public final void a(Context context, i iVar, j jVar) {
        b next;
        WindowManager.LayoutParams attributes;
        iBinder = null;
        IBinder iBinder = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        x xVar = x.f36258a;
        if (activity == null) {
            jVar.accept(new n(xVar));
            return;
        }
        ReentrantLock reentrantLock = f9163d;
        reentrantLock.lock();
        try {
            SidecarCompat sidecarCompat = this.f9164a;
            if (sidecarCompat == null) {
                jVar.accept(new n(xVar));
                reentrantLock.unlock();
                return;
            }
            CopyOnWriteArrayList<b> copyOnWriteArrayList = this.f9165b;
            boolean z10 = false;
            if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                Iterator<b> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    if (it.next().f9167a.equals(activity)) {
                        z10 = true;
                        break;
                    }
                }
            }
            b bVar = new b(activity, iVar, jVar);
            copyOnWriteArrayList.add(bVar);
            if (z10) {
                Iterator<b> it2 = copyOnWriteArrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!activity.equals(next.f9167a));
                b bVar2 = next;
                n nVar = bVar2 != null ? bVar2.f9169c : null;
                if (nVar != null) {
                    bVar.f9169c = nVar;
                    bVar.f9168b.accept(nVar);
                }
            } else {
                Window window = activity.getWindow();
                if (window != null && (attributes = window.getAttributes()) != null) {
                    iBinder = attributes.token;
                }
                if (iBinder != null) {
                    sidecarCompat.c(iBinder, activity);
                } else {
                    activity.getWindow().getDecorView().addOnAttachStateChangeListener(new SidecarCompat.c(sidecarCompat, activity));
                }
            }
            Unit unit = Unit.f62964a;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // H5.a
    public final void b(j jVar) {
        synchronized (f9163d) {
            try {
                if (this.f9164a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<b> it = this.f9165b.iterator();
                l.f(it, "iterator(...)");
                while (it.hasNext()) {
                    b next = it.next();
                    if (next.f9168b == jVar) {
                        arrayList.add(next);
                    }
                }
                this.f9165b.removeAll(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Activity activity = ((b) it2.next()).f9167a;
                    CopyOnWriteArrayList<b> copyOnWriteArrayList = this.f9165b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator<b> it3 = copyOnWriteArrayList.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (it3.next().f9167a.equals(activity)) {
                                }
                            }
                        }
                    }
                    SidecarCompat sidecarCompat = this.f9164a;
                    if (sidecarCompat != null) {
                        sidecarCompat.b(activity);
                    }
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
