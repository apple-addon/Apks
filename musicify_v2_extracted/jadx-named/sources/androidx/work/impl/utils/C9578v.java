package androidx.work.impl.utils;

import androidx.work.C9553b;
import androidx.work.impl.WorkDatabase;
import java.util.Objects;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.C19963E;
import p258M5.AbstractC3639r;
import p258M5.C3615C;
import p424U5.C6661v;
import p424U5.C6665z;
import p710j8.C19329C;
import p756m0.C20448q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: androidx.work.impl.utils.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9578v implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34652a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f34653b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f34654c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f34655d;

    public /* synthetic */ C9578v(Object obj, Object obj2, Object obj3, int i10) {
        this.f34652a = i10;
        this.f34653b = obj;
        this.f34654c = obj2;
        this.f34655d = obj3;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f34652a) {
            case 0:
                C9579w c9579w = (C9579w) this.f34653b;
                c9579w.getClass();
                UUID uuid = (UUID) this.f34654c;
                String string = uuid.toString();
                AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
                uuid.toString();
                C9553b c9553b = (C9553b) this.f34655d;
                Objects.toString(c9553b);
                abstractC3639rM5643a.getClass();
                WorkDatabase workDatabase = c9579w.f34656a;
                workDatabase.beginTransaction();
                try {
                    C6665z c6665zMo8972i = workDatabase.mo13940g().mo8972i(string);
                    if (c6665zMo8972i == null) {
                        throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    if (c6665zMo8972i.f22453b == C3615C.b.RUNNING) {
                        workDatabase.mo13939f().mo9021c(new C6661v(string, c9553b));
                    } else {
                        AbstractC3639r.m5643a().getClass();
                    }
                    workDatabase.setTransactionSuccessful();
                    workDatabase.endTransaction();
                    return null;
                } catch (Throwable th2) {
                    try {
                        AbstractC3639r.m5643a().getClass();
                        throw th2;
                    } catch (Throwable th3) {
                        workDatabase.endTransaction();
                        throw th3;
                    }
                }
            case 1:
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) this.f34653b;
                C19329C c19329c = (C19329C) this.f34654c;
                interfaceC21233l.invoke(c19329c);
                ((InterfaceC21233l) this.f34655d).invoke(c19329c);
                return Unit.f64582a;
            default:
                C20448q.m26961h((C19963E) this.f34653b, (C19963E) this.f34655d, (C20448q) this.f34654c);
                return Unit.f64582a;
        }
    }
}
