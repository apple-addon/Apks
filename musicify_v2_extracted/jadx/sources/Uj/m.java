package Uj;

import Nj.K;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f22943a = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f22944b = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f22945c = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.v {
        @Override // kotlin.jvm.internal.v, p445vi.m
        public final Object get() {
            return this.receiver.getClass().getSimpleName();
        }
    }

    public final boolean c(m mVar, int i10) {
        while (true) {
            m mVarD = d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f22944b;
            if (mVarD == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    mVarD = (m) obj;
                    if (!mVarD.g()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(mVarD);
                }
            }
            if (mVarD instanceof k) {
                return (((k) mVarD).f22942d & i10) == 0 && mVarD.c(mVar, i10);
            }
            atomicReferenceFieldUpdater.set(mVar, mVarD);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f22943a;
            atomicReferenceFieldUpdater2.set(mVar, this);
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(mVarD, this, mVar)) {
                    mVar.e(this);
                    return true;
                }
            } while (atomicReferenceFieldUpdater2.get(mVarD) == this);
        }
    }

    public final m d() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f22944b;
            m mVar = (m) atomicReferenceFieldUpdater2.get(this);
            m mVar2 = mVar;
            while (true) {
                m mVar3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = f22943a;
                    obj = atomicReferenceFieldUpdater.get(mVar2);
                    if (obj == this) {
                        if (mVar == mVar2) {
                            return mVar2;
                        }
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, mVar, mVar2)) {
                            if (atomicReferenceFieldUpdater2.get(this) != mVar) {
                                break;
                            }
                        }
                        return mVar2;
                    }
                    if (g()) {
                        return null;
                    }
                    if (!(obj instanceof s)) {
                        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        mVar3 = mVar2;
                        mVar2 = (m) obj;
                    } else {
                        if (mVar3 != null) {
                            break;
                        }
                        mVar2 = (m) atomicReferenceFieldUpdater2.get(mVar2);
                    }
                }
                m mVar4 = ((s) obj).f22959a;
                while (!atomicReferenceFieldUpdater.compareAndSet(mVar3, mVar2, mVar4)) {
                    if (atomicReferenceFieldUpdater.get(mVar3) != mVar2) {
                        break;
                    }
                }
                mVar2 = mVar3;
            }
        }
    }

    public final void e(m mVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f22944b;
            m mVar2 = (m) atomicReferenceFieldUpdater.get(mVar);
            if (f22943a.get(this) != mVar) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(mVar, mVar2, this)) {
                    if (g()) {
                        mVar.d();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(mVar) == mVar2);
        }
    }

    public final m f() {
        m mVar;
        Object obj = f22943a.get(this);
        s sVar = obj instanceof s ? (s) obj : null;
        if (sVar != null && (mVar = sVar.f22959a) != null) {
            return mVar;
        }
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (m) obj;
    }

    public boolean g() {
        return f22943a.get(this) instanceof s;
    }

    public String toString() {
        return new a(this, K.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + K.e(this);
    }
}
