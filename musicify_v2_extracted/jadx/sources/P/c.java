package P;

import Re.InterfaceC1976s0;
import Re.c4;
import X.C2677d;
import X.O;
import X.r;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC1976s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f15198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15200c;

    public c(c4 c4Var, String str, ArrayList arrayList) {
        this.f15198a = str;
        this.f15199b = arrayList;
        this.f15200c = c4Var;
    }

    @Override // Re.InterfaceC1976s0
    public void a(String str, int i10, IOException iOException, byte[] bArr, Map map) throws Throwable {
        ((c4) this.f15200c).C(true, i10, iOException, bArr, (String) this.f15198a, (ArrayList) this.f15199b);
    }

    public c(C2677d c2677d, r rVar, O o10) {
        this.f15198a = c2677d;
        this.f15199b = rVar;
        this.f15200c = o10;
    }
}
