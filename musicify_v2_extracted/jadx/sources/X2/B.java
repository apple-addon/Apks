package X2;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p456wa.N0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25495a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f25496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f25498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f25499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f25500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f25501g;

    public /* synthetic */ B(int i10, int i11, String str, ArrayList arrayList, List list, p308oi.a aVar) {
        this.f25496b = str;
        this.f25499e = arrayList;
        this.f25497c = i10;
        this.f25500f = list;
        this.f25501g = aVar;
        this.f25498d = i11;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f25495a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f25498d | 1);
                E e10 = (E) this.f25499e;
                int i10 = this.f25497c;
                C2704f c2704f = (C2704f) this.f25501g;
                D.b(e10, this.f25496b, (s) this.f25500f, i10, c2704f, (InterfaceC6988n) obj, iM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(this.f25498d | 1);
                ArrayList arrayList = (ArrayList) this.f25499e;
                List list = (List) this.f25500f;
                p308oi.a aVar = (p308oi.a) this.f25501g;
                String str = this.f25496b;
                N0.a(this.f25497c, iM2, str, arrayList, list, aVar, (InterfaceC6988n) obj);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ B(E e10, String str, s sVar, int i10, C2704f c2704f, int i11) {
        this.f25499e = e10;
        this.f25496b = str;
        this.f25500f = sVar;
        this.f25497c = i10;
        this.f25501g = c2704f;
        this.f25498d = i11;
    }
}
