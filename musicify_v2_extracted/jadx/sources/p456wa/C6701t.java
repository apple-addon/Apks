package p456wa;

import O0.i;
import S.A;
import V0.C2558y;
import android.graphics.Bitmap;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import java.util.List;
import kotlin.Unit;
import p308oi.a;
import p308oi.l;
import p308oi.q;
import p446w0.C6455m5;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: wa.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6701t implements q<A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<Bitmap> f82171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f82172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicSummaries f82173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l<MediaEntity, Unit> f82174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List<Bitmap> f82175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MusicSummaries f82176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f82177h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f82178j;

    /* JADX WARN: Multi-variable type inference failed */
    public C6701t(int i10, List<Bitmap> list, String str, MusicSummaries musicSummaries, l<? super MediaEntity, Unit> lVar, List<Bitmap> list2, MusicSummaries musicSummaries2, String str2, a<Unit> aVar) {
        this.f82170a = i10;
        this.f82171b = list;
        this.f82172c = str;
        this.f82173d = musicSummaries;
        this.f82174e = lVar;
        this.f82175f = list2;
        this.f82176g = musicSummaries2;
        this.f82177h = str2;
        this.f82178j = aVar;
    }

    @Override // p308oi.q
    public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        A Card = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(Card, "$this$Card");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(Card) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            float f10 = C6704w.f82187a;
            i iVarA = Card.a(0.6f, true);
            long j10 = C2558y.f23310h;
            C6455m5.a(iVarA, null, j10, 0L, 0.0f, 0.0f, null, H0.i.c(1351474605, true, new r(this.f82170a, this.f82171b, this.f82172c, this.f82173d, this.f82174e), interfaceC6988n2), interfaceC6988n2, 12583296, 122);
            C6455m5.a(Card.a(0.4f, true), null, j10, 0L, 0.0f, 0.0f, null, H0.i.c(415449366, true, new C6700s(this.f82170a, this.f82175f, this.f82176g, this.f82174e, this.f82177h, this.f82178j), interfaceC6988n2), interfaceC6988n2, 12583296, 122);
        }
        return Unit.f62964a;
    }
}
