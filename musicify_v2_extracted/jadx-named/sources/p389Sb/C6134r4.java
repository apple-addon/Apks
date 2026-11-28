package p389Sb;

import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.mediaapi.models.Album;
import kotlin.Unit;
import p282N8.C3932d;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p293O.C4239p;
import p368Rb.C5054I;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Sb.r4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6134r4 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20702a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20703b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20704c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f20705d;

    public /* synthetic */ C6134r4(Object obj, Object obj2, Object obj3, int i10) {
        this.f20702a = i10;
        this.f20703b = obj;
        this.f20704c = obj2;
        this.f20705d = obj3;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f20705d;
        Object obj2 = this.f20703b;
        Object obj3 = this.f20704c;
        switch (this.f20702a) {
            case 0:
                C4101g.m6221c((InterfaceC4052G) obj2, null, null, new C6141s4((C4239p) obj, null), 3);
                InterfaceC21222a<Unit> interfaceC21222a = ((C6099m4) obj3).f20578b;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                break;
            default:
                int i10 = AlbumPageFragment.f40849k;
                Album album = (Album) obj3;
                C5054I.m7347c((String) obj2, 0, "EditorialHero", album.getContentType(), album.getKind(), album.getTitle(), null, null, false, null, (C3932d) obj, null, null, 7104);
                break;
        }
        return Unit.f64582a;
    }
}
