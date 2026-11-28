package p283ne;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import p206je.C5158e;
import p227ke.a;
import p245le.InterfaceC5399d;
import p245le.InterfaceC5406k;

/* JADX INFO: renamed from: ne.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5532g<T extends IInterface> extends AbstractC5527b<T> implements a.f {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final C5529d f66014c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Set f66015d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final Account f66016e0;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC5532g(Context context, Looper looper, int i10, C5529d c5529d, InterfaceC5399d interfaceC5399d, InterfaceC5406k interfaceC5406k) {
        f0 f0VarA = AbstractC5533h.a(context);
        C5158e c5158e = C5158e.f61153d;
        C5538m.h(interfaceC5399d);
        C5538m.h(interfaceC5406k);
        super(context, looper, f0VarA, c5158e, i10, new C5549y(interfaceC5399d), new C5550z(interfaceC5406k), c5529d.f65972f);
        this.f66014c0 = c5529d;
        this.f66016e0 = c5529d.f65967a;
        Set set = c5529d.f65969c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.f66015d0 = set;
    }

    @Override // ke.a.f
    public final Set<Scope> i() {
        return g() ? this.f66015d0 : Collections.EMPTY_SET;
    }

    @Override // p283ne.AbstractC5527b
    public final Account t() {
        return this.f66016e0;
    }

    @Override // p283ne.AbstractC5527b
    public final Executor v() {
        return null;
    }

    @Override // p283ne.AbstractC5527b
    public final Set<Scope> y() {
        return this.f66015d0;
    }
}
