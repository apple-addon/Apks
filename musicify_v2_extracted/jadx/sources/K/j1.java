package K;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9707a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f9710d;

    public /* synthetic */ j1(m1 m1Var, int i10, p252m1.y0 y0Var) {
        this.f9709c = m1Var;
        this.f9708b = i10;
        this.f9710d = y0Var;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        String title;
        Object obj2 = this.f9709c;
        int i10 = this.f9708b;
        Object obj3 = this.f9710d;
        switch (this.f9707a) {
            case 0:
                m1.y0.a aVar = (m1.y0.a) obj;
                m1 m1Var = (m1) obj2;
                int iP = m1Var.f9745L.f9759a.p();
                if (iP < 0) {
                    iP = 0;
                }
                if (iP <= i10) {
                    i10 = iP;
                }
                int i11 = -i10;
                boolean z10 = m1Var.f9746M;
                int i12 = z10 ? 0 : i11;
                if (!z10) {
                    i11 = 0;
                }
                aVar.f65024a = true;
                m1.y0.a.l(aVar, (p252m1.y0) obj3, i12, i11);
                Unit unit = Unit.f62964a;
                aVar.f65024a = false;
                break;
            default:
                com.apple.android.music.replayinapp.a assetKind = (com.apple.android.music.replayinapp.a) obj;
                kotlin.jvm.internal.l.g(assetKind, "assetKind");
                Bundle bundle = new Bundle();
                Relationship relationship = (Relationship) obj3;
                if (relationship == null || (title = relationship.getTitle()) == null) {
                    title = "";
                }
                bundle.putString("KEY_RELATIONSHIP_TITLE", title);
                bundle.putInt("KEY_SHELF_INDEX", i10);
                ((p308oi.p) obj2).invoke(assetKind, bundle);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ j1(p308oi.p pVar, Relationship relationship, int i10) {
        this.f9709c = pVar;
        this.f9710d = relationship;
        this.f9708b = i10;
    }
}
