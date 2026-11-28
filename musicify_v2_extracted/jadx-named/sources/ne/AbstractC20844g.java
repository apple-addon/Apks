package ne;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import je.C19515e;
import ke.C19920a;
import p750le.InterfaceC20358d;
import p750le.InterfaceC20371k;

/* JADX INFO: renamed from: ne.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC20844g<T extends IInterface> extends AbstractC20834b<T> implements C19920a.f {

    /* JADX INFO: renamed from: c0 */
    public final C20838d f67672c0;

    /* JADX INFO: renamed from: d0 */
    public final Set f67673d0;

    /* JADX INFO: renamed from: e0 */
    public final Account f67674e0;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC20844g(Context context, Looper looper, int i10, C20838d c20838d, InterfaceC20358d interfaceC20358d, InterfaceC20371k interfaceC20371k) {
        C20843f0 c20843f0M27416a = AbstractC20846h.m27416a(context);
        C19515e c19515e = C19515e.f62742d;
        C20856m.m27427h(interfaceC20358d);
        C20856m.m27427h(interfaceC20371k);
        super(context, looper, c20843f0M27416a, c19515e, i10, new C20868y(interfaceC20358d), new C20869z(interfaceC20371k), c20838d.f67629f);
        this.f67672c0 = c20838d;
        this.f67674e0 = c20838d.f67624a;
        Set set = c20838d.f67626c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.f67673d0 = set;
    }

    @Override // ke.C19920a.f
    /* JADX INFO: renamed from: i */
    public final Set<Scope> mo26395i() {
        return mo1503g() ? this.f67673d0 : Collections.EMPTY_SET;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: t */
    public final Account mo27408t() {
        return this.f67674e0;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: v */
    public final Executor mo27409v() {
        return null;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: y */
    public final Set<Scope> mo27410y() {
        return this.f67673d0;
    }
}
