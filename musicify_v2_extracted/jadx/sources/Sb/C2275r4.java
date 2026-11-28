package Sb;

import Nj.C1699g;
import O.C1768p;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.mediaapi.models.Album;
import kotlin.Unit;

/* JADX INFO: renamed from: Sb.r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2275r4 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f20442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f20443d;

    public /* synthetic */ C2275r4(Object obj, Object obj2, Object obj3, int i10) {
        this.f20440a = i10;
        this.f20441b = obj;
        this.f20442c = obj2;
        this.f20443d = obj3;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f20443d;
        Object obj2 = this.f20441b;
        Object obj3 = this.f20442c;
        switch (this.f20440a) {
            case 0:
                C1699g.c((Nj.G) obj2, null, null, new C2282s4((C1768p) obj, null), 3);
                p308oi.a<Unit> aVar = ((C2241m4) obj3).f20317b;
                if (aVar != null) {
                    aVar.invoke();
                }
                break;
            default:
                int i10 = AlbumPageFragment.f39671k;
                Album album = (Album) obj3;
                Rb.I.c((String) obj2, 0, "EditorialHero", album.getContentType(), album.getKind(), album.getTitle(), null, null, false, null, (N8.d) obj, null, null, 7104);
                break;
        }
        return Unit.f62964a;
    }
}
