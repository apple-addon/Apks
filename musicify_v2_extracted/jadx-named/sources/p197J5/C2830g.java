package p197J5;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import androidx.window.layout.adapter.sidecar.SidecarCompat;
import bi.C10085x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p135G5.C1554j;
import p135G5.C1558n;
import p156H5.InterfaceC1899a;
import p544a5.ExecutorC8417i;

/* JADX INFO: renamed from: J5.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2830g implements InterfaceC1899a {

    /* JADX INFO: renamed from: c */
    public static volatile C2830g f9273c;

    /* JADX INFO: renamed from: d */
    public static final ReentrantLock f9274d = new ReentrantLock();

    /* JADX INFO: renamed from: a */
    public final SidecarCompat f9275a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList<b> f9276b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: J5.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {
        public a() {
        }
    }

    /* JADX INFO: renamed from: J5.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Activity f9278a;

        /* JADX INFO: renamed from: b */
        public final C1554j f9279b;

        /* JADX INFO: renamed from: c */
        public C1558n f9280c;

        public b(Activity activity, ExecutorC8417i executorC8417i, C1554j c1554j) {
            this.f9278a = activity;
            this.f9279b = c1554j;
        }
    }

    public C2830g(SidecarCompat sidecarCompat) {
        this.f9275a = sidecarCompat;
        if (sidecarCompat != null) {
            sidecarCompat.m13919d(new a());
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
    @Override // p156H5.InterfaceC1899a
    /* JADX INFO: renamed from: a */
    public final void mo3204a(Context context, ExecutorC8417i executorC8417i, C1554j c1554j) {
        b next;
        WindowManager.LayoutParams attributes;
        iBinder = null;
        IBinder iBinder = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        C10085x c10085x = C10085x.f36819a;
        if (activity == null) {
            c1554j.accept(new C1558n(c10085x));
            return;
        }
        ReentrantLock reentrantLock = f9274d;
        reentrantLock.lock();
        try {
            SidecarCompat sidecarCompat = this.f9275a;
            if (sidecarCompat == null) {
                c1554j.accept(new C1558n(c10085x));
                reentrantLock.unlock();
                return;
            }
            CopyOnWriteArrayList<b> copyOnWriteArrayList = this.f9276b;
            boolean z10 = false;
            if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                Iterator<b> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    if (it.next().f9278a.equals(activity)) {
                        z10 = true;
                        break;
                    }
                }
            }
            b bVar = new b(activity, executorC8417i, c1554j);
            copyOnWriteArrayList.add(bVar);
            if (z10) {
                Iterator<b> it2 = copyOnWriteArrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!activity.equals(next.f9278a));
                b bVar2 = next;
                C1558n c1558n = bVar2 != null ? bVar2.f9280c : null;
                if (c1558n != null) {
                    bVar.f9280c = c1558n;
                    bVar.f9279b.accept(c1558n);
                }
            } else {
                Window window = activity.getWindow();
                if (window != null && (attributes = window.getAttributes()) != null) {
                    iBinder = attributes.token;
                }
                if (iBinder != null) {
                    sidecarCompat.m13918c(iBinder, activity);
                } else {
                    activity.getWindow().getDecorView().addOnAttachStateChangeListener(new SidecarCompat.ViewOnAttachStateChangeListenerC9547c(sidecarCompat, activity));
                }
            }
            Unit unit = Unit.f64582a;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // p156H5.InterfaceC1899a
    /* JADX INFO: renamed from: b */
    public final void mo3205b(C1554j c1554j) {
        synchronized (f9274d) {
            try {
                if (this.f9275a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<b> it = this.f9276b.iterator();
                C19981l.m26524f(it, "iterator(...)");
                while (it.hasNext()) {
                    b next = it.next();
                    if (next.f9279b == c1554j) {
                        arrayList.add(next);
                    }
                }
                this.f9276b.removeAll(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Activity activity = ((b) it2.next()).f9278a;
                    CopyOnWriteArrayList<b> copyOnWriteArrayList = this.f9276b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator<b> it3 = copyOnWriteArrayList.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (it3.next().f9278a.equals(activity)) {
                                }
                            }
                        }
                    }
                    SidecarCompat sidecarCompat = this.f9275a;
                    if (sidecarCompat != null) {
                        sidecarCompat.m13917b(activity);
                    }
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
