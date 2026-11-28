package p457wb;

import java.io.IOException;
import java.util.Objects;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.c;
import p400tb.b;
import p476xb.a;
import p476xb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f82273b;

    public n() {
        this(null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p476xb.d
    public final Object a(a aVar, c cVar) throws IOException {
        m mVar;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i10 = mVar.f82271d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f82271d = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, cVar);
            }
        } else {
            mVar = new m(this, cVar);
        }
        Object objA = mVar.f82269b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = mVar.f82271d;
        if (i11 == 0) {
            r.b(objA);
            String str = this.f82272a;
            if (str != null) {
                Objects.toString(aVar.f83729a.getUri());
                tb.c.a aVar3 = new tb.c.a();
                aVar3.f(str);
                b bVarA = aVar3.a();
                mVar.f82268a = this;
                mVar.f82271d = 1;
                objA = p400tb.c.a(bVarA, mVar);
                if (objA == aVar2) {
                    return aVar2;
                }
            }
            String str2 = this.f82273b;
            return d.a.Success;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = mVar.f82268a;
        r.b(objA);
        String str3 = this.f82273b;
        return d.a.Success;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!n.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        l.e(obj, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.GoToButtonAction");
        return l.c(this.f82272a, ((n) obj).f82272a);
    }

    public final int hashCode() {
        String str = this.f82272a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // p476xb.d
    public final d.c type() {
        return d.c.GoToButton;
    }

    public n(String str) {
        this.f82272a = str;
        this.f82273b = n.class.getSimpleName();
    }
}
