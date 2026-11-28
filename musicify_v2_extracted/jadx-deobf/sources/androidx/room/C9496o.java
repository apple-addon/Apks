package androidx.room;

import ai.C8541r;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import bi.C10075n;
import bi.C10083v;
import bi.C10087z;
import ci.C10366i;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p129G.C1477b;
import p149Gj.C1732w;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p334Pj.EnumC4675a;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.room.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9496o {

    /* JADX INFO: renamed from: a */
    public final String f34290a;

    /* JADX INFO: renamed from: b */
    public final C9491j f34291b;

    /* JADX INFO: renamed from: c */
    public final Context f34292c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC4052G f34293d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f34294e;

    /* JADX INFO: renamed from: f */
    public int f34295f;

    /* JADX INFO: renamed from: g */
    public InterfaceC9489h f34296g;

    /* JADX INFO: renamed from: h */
    public final C4881o0 f34297h;

    /* JADX INFO: renamed from: i */
    public final b f34298i;

    /* JADX INFO: renamed from: j */
    public final a f34299j;

    /* JADX INFO: renamed from: k */
    public final c f34300k;

    /* JADX INFO: renamed from: androidx.room.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC9488g.a {

        /* JADX INFO: renamed from: androidx.room.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.room.MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1", m24904f = "MultiInstanceInvalidationClient.android.kt", m24905l = {87}, m24906m = "invokeSuspend")
        public static final class C26112a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public Set f34302a;

            /* JADX INFO: renamed from: b */
            public int f34303b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String[] f34304c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C9496o f34305d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26112a(String[] strArr, C9496o c9496o, Continuation<? super C26112a> continuation) {
                super(2, continuation);
                this.f34304c = strArr;
                this.f34305d = c9496o;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26112a(this.f34304c, this.f34305d, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26112a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                Set<String> tables;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f34303b;
                C9496o c9496o = this.f34305d;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    String[] strArr = this.f34304c;
                    Object[] elements = Arrays.copyOf(strArr, strArr.length);
                    C19981l.m26525g(elements, "elements");
                    Set setM14383q0 = C10075n.m14383q0(elements);
                    C4881o0 c4881o0 = c9496o.f34297h;
                    this.f34302a = setM14383q0;
                    this.f34303b = 1;
                    if (c4881o0.emit(setM14383q0, this) == enumC18475a) {
                        return enumC18475a;
                    }
                    tables = setM14383q0;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    tables = this.f34302a;
                    C8541r.m11034b(obj);
                }
                C9491j c9491j = c9496o.f34291b;
                C19981l.m26525g(tables, "tables");
                ReentrantLock reentrantLock = c9491j.f34270e;
                reentrantLock.lock();
                try {
                    List<C9499r> listM14426M0 = C10083v.m14426M0(c9491j.f34269d.values());
                    reentrantLock.unlock();
                    for (C9499r c9499r : listM14426M0) {
                        C9491j.a aVar = c9499r.f34315a;
                        aVar.getClass();
                        if (!(aVar instanceof b)) {
                            String[] strArr2 = c9499r.f34317c;
                            int length = strArr2.length;
                            Set<String> setM2531e = C10087z.f36821a;
                            if (length != 0) {
                                if (length == 1) {
                                    Set set = tables;
                                    if (!(set instanceof Collection) || !set.isEmpty()) {
                                        Iterator it = set.iterator();
                                        while (it.hasNext()) {
                                            if (C1732w.m2980y((String) it.next(), strArr2[0], true)) {
                                                setM2531e = c9499r.f34318d;
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    C10366i c10366i = new C10366i();
                                    for (String str : tables) {
                                        for (String str2 : strArr2) {
                                            if (C1732w.m2980y(str2, str, true)) {
                                                c10366i.add(str2);
                                                break;
                                            }
                                        }
                                    }
                                    setM2531e = C1477b.m2531e(c10366i);
                                }
                            }
                            if (!setM2531e.isEmpty()) {
                                c9499r.f34315a.mo13827a(setM2531e);
                            }
                        }
                    }
                    return Unit.f64582a;
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
        }

        public a() {
            attachInterface(this, InterfaceC9488g.f34261a);
        }

        @Override // androidx.room.InterfaceC9488g
        /* JADX INFO: renamed from: d0 */
        public final void mo13850d0(String[] tables) {
            C19981l.m26525g(tables, "tables");
            C9496o c9496o = C9496o.this;
            C4101g.m6221c(c9496o.f34293d, null, null, new C26112a(tables, c9496o, null), 3);
        }
    }

    /* JADX INFO: renamed from: androidx.room.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends C9491j.a {
        public b(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.C9491j.a
        /* JADX INFO: renamed from: a */
        public final void mo13827a(Set<String> tables) {
            C19981l.m26525g(tables, "tables");
            C9496o c9496o = C9496o.this;
            if (c9496o.f34294e.get()) {
                return;
            }
            try {
                InterfaceC9489h interfaceC9489h = c9496o.f34296g;
                if (interfaceC9489h != null) {
                    interfaceC9489h.mo13824D1(c9496o.f34295f, (String[]) tables.toArray(new String[0]));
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
            InterfaceC9489h interfaceC9489h;
            C19981l.m26525g(name, "name");
            C19981l.m26525g(service, "service");
            int i10 = InterfaceC9489h.a.f34264f;
            IInterface iInterfaceQueryLocalInterface = service.queryLocalInterface(InterfaceC9489h.f34263b);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC9489h)) {
                InterfaceC9489h.a.C26110a c26110a = new InterfaceC9489h.a.C26110a();
                c26110a.f34265f = service;
                interfaceC9489h = c26110a;
            } else {
                interfaceC9489h = (InterfaceC9489h) iInterfaceQueryLocalInterface;
            }
            C9496o c9496o = C9496o.this;
            c9496o.f34296g = interfaceC9489h;
            try {
                c9496o.f34295f = interfaceC9489h.mo13826u2(c9496o.f34299j, c9496o.f34290a);
            } catch (RemoteException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName name) {
            C19981l.m26525g(name, "name");
            C9496o.this.f34296g = null;
        }
    }

    public C9496o(Context context, String name, C9491j c9491j) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(name, "name");
        this.f34290a = name;
        this.f34291b = c9491j;
        this.f34292c = context.getApplicationContext();
        this.f34293d = c9491j.f34266a.getCoroutineScope();
        this.f34294e = new AtomicBoolean(true);
        this.f34297h = C4885q0.m7124a(0, 0, EnumC4675a.SUSPEND);
        this.f34298i = new b(c9491j.f34267b);
        this.f34299j = new a();
        this.f34300k = new c();
    }
}
