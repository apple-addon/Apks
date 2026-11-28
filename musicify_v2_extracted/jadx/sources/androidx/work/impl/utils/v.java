package androidx.work.impl.utils;

import M5.C;
import U5.C2447v;
import U5.z;
import androidx.work.impl.WorkDatabase;
import java.util.Objects;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34134d;

    public /* synthetic */ v(Object obj, Object obj2, Object obj3, int i10) {
        this.f34131a = i10;
        this.f34132b = obj;
        this.f34133c = obj2;
        this.f34134d = obj3;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f34131a) {
            case 0:
                w wVar = (w) this.f34132b;
                wVar.getClass();
                UUID uuid = (UUID) this.f34133c;
                String string = uuid.toString();
                M5.r rVarA = M5.r.a();
                uuid.toString();
                androidx.work.b bVar = (androidx.work.b) this.f34134d;
                Objects.toString(bVar);
                rVarA.getClass();
                WorkDatabase workDatabase = wVar.f34135a;
                workDatabase.beginTransaction();
                try {
                    z zVarI = workDatabase.g().i(string);
                    if (zVarI == null) {
                        throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    if (zVarI.f22170b == C.b.RUNNING) {
                        workDatabase.f().c(new C2447v(string, bVar));
                    } else {
                        M5.r.a().getClass();
                    }
                    workDatabase.setTransactionSuccessful();
                    workDatabase.endTransaction();
                    return null;
                } catch (Throwable th2) {
                    try {
                        M5.r.a().getClass();
                        throw th2;
                    } catch (Throwable th3) {
                        workDatabase.endTransaction();
                        throw th3;
                    }
                }
            case 1:
                p308oi.l lVar = (p308oi.l) this.f34132b;
                p200j8.C c10 = (p200j8.C) this.f34133c;
                lVar.invoke(c10);
                ((p308oi.l) this.f34134d).invoke(c10);
                return Unit.f62964a;
            default:
                p251m0.q.h((E) this.f34132b, (E) this.f34134d, (p251m0.q) this.f34133c);
                return Unit.f62964a;
        }
    }
}
