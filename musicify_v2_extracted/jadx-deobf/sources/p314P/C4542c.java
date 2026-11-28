package p314P;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import p371Re.C5259c4;
import p371Re.InterfaceC5351s0;
import p477X.C7527O;
import p477X.C7541d;
import p477X.C7555r;

/* JADX INFO: renamed from: P.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4542c implements InterfaceC5351s0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f15387a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15388b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15389c;

    public C4542c(C5259c4 c5259c4, String str, ArrayList arrayList) {
        this.f15387a = str;
        this.f15388b = arrayList;
        this.f15389c = c5259c4;
    }

    @Override // p371Re.InterfaceC5351s0
    /* JADX INFO: renamed from: a */
    public void mo1682a(String str, int i10, IOException iOException, byte[] bArr, Map map) throws Throwable {
        ((C5259c4) this.f15389c).m7661C(true, i10, iOException, bArr, (String) this.f15387a, (ArrayList) this.f15388b);
    }

    public C4542c(C7541d c7541d, C7555r c7555r, C7527O c7527o) {
        this.f15387a = c7541d;
        this.f15388b = c7555r;
        this.f15389c = c7527o;
    }
}
