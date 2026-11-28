package androidx.room;

import Nj.C1699g;
import Qj.o0;
import Qj.q0;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.room.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2981o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2976j f33776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f33777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Nj.G f33778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f33779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33780f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC2974h f33781g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o0 f33782h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f33783i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f33784j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f33785k;

    /* JADX INFO: renamed from: androidx.room.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC2973g.a {

        /* JADX INFO: renamed from: androidx.room.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.room.MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1", f = "MultiInstanceInvalidationClient.android.kt", l = {87}, m = "invokeSuspend")
        public static final class C0404a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Set f33787a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f33788b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String[] f33789c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ C2981o f33790d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0404a(String[] strArr, C2981o c2981o, Continuation<? super C0404a> continuation) {
                super(2, continuation);
                this.f33789c = strArr;
                this.f33790d = c2981o;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0404a(this.f33789c, this.f33790d, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((C0404a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Set<String> tables;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f33788b;
                C2981o c2981o = this.f33790d;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    String[] strArr = this.f33789c;
                    Object[] elements = Arrays.copyOf(strArr, strArr.length);
                    kotlin.jvm.internal.l.g(elements, "elements");
                    Set setQ0 = p042bi.n.q0(elements);
                    o0 o0Var = c2981o.f33782h;
                    this.f33787a = setQ0;
                    this.f33788b = 1;
                    if (o0Var.emit(setQ0, this) == aVar) {
                        return aVar;
                    }
                    tables = setQ0;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    tables = this.f33787a;
                    p020ai.r.b(obj);
                }
                C2976j c2976j = c2981o.f33776b;
                kotlin.jvm.internal.l.g(tables, "tables");
                ReentrantLock reentrantLock = c2976j.f33755e;
                reentrantLock.lock();
                try {
                    List<r> listM0 = p042bi.v.M0(c2976j.f33754d.values());
                    reentrantLock.unlock();
                    for (r rVar : listM0) {
                        C2976j.a aVar2 = rVar.f33800a;
                        aVar2.getClass();
                        if (!(aVar2 instanceof b)) {
                            String[] strArr2 = rVar.f33802c;
                            int length = strArr2.length;
                            Set<String> setE = p042bi.z.f36260a;
                            if (length != 0) {
                                if (length == 1) {
                                    Set set = tables;
                                    if (!(set instanceof Collection) || !set.isEmpty()) {
                                        Iterator it = set.iterator();
                                        while (it.hasNext()) {
                                            if (Gj.w.y((String) it.next(), strArr2[0], true)) {
                                                setE = rVar.f33803d;
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    p064ci.i iVar = new p064ci.i();
                                    for (String str : tables) {
                                        for (String str2 : strArr2) {
                                            if (Gj.w.y(str2, str, true)) {
                                                iVar.add(str2);
                                                break;
                                            }
                                        }
                                    }
                                    setE = G.b.e(iVar);
                                }
                            }
                            if (!setE.isEmpty()) {
                                rVar.f33800a.a(setE);
                            }
                        }
                    }
                    return Unit.f62964a;
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
        }

        public a() {
            attachInterface(this, InterfaceC2973g.f33746a);
        }

        @Override // androidx.room.InterfaceC2973g
        public final void d0(String[] tables) {
            kotlin.jvm.internal.l.g(tables, "tables");
            C2981o c2981o = C2981o.this;
            C1699g.c(c2981o.f33778d, null, null, new C0404a(tables, c2981o, null), 3);
        }
    }

    /* JADX INFO: renamed from: androidx.room.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends C2976j.a {
        public b(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.C2976j.a
        public final void a(Set<String> tables) {
            kotlin.jvm.internal.l.g(tables, "tables");
            C2981o c2981o = C2981o.this;
            if (c2981o.f33779e.get()) {
                return;
            }
            try {
                InterfaceC2974h interfaceC2974h = c2981o.f33781g;
                if (interfaceC2974h != null) {
                    interfaceC2974h.D1(c2981o.f33780f, (String[]) tables.toArray(new String[0]));
                }
            } catch (RemoteException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.room.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements ServiceConnection {
        public c() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName name, IBinder service) {
            InterfaceC2974h interfaceC2974h;
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(service, "service");
            int i10 = InterfaceC2974h.a.f33749f;
            IInterface iInterfaceQueryLocalInterface = service.queryLocalInterface(InterfaceC2974h.f33748b);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2974h)) {
                InterfaceC2974h.a.C0402a c0402a = new InterfaceC2974h.a.C0402a();
                c0402a.f33750f = service;
                interfaceC2974h = c0402a;
            } else {
                interfaceC2974h = (InterfaceC2974h) iInterfaceQueryLocalInterface;
            }
            C2981o c2981o = C2981o.this;
            c2981o.f33781g = interfaceC2974h;
            try {
                c2981o.f33780f = interfaceC2974h.u2(c2981o.f33784j, c2981o.f33775a);
            } catch (RemoteException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName name) {
            kotlin.jvm.internal.l.g(name, "name");
            C2981o.this.f33781g = null;
        }
    }

    public C2981o(Context context, String name, C2976j c2976j) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(name, "name");
        this.f33775a = name;
        this.f33776b = c2976j;
        this.f33777c = context.getApplicationContext();
        this.f33778d = c2976j.f33751a.getCoroutineScope();
        this.f33779e = new AtomicBoolean(true);
        this.f33782h = q0.a(0, 0, Pj.a.SUSPEND);
        this.f33783i = new b(c2976j.f33752b);
        this.f33784j = new a();
        this.f33785k = new c();
    }
}
