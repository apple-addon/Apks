package p930wa;

import android.graphics.Bitmap;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p377S.InterfaceC5512A;
import p438V0.C7017y;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p920w0.C24147m5;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: wa.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24633t implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f84014a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List<Bitmap> f84015b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f84016c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MusicSummaries f84017d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<MediaEntity, Unit> f84018e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ List<Bitmap> f84019f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ MusicSummaries f84020g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f84021h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC21222a<Unit> f84022j;

    /* JADX WARN: Multi-variable type inference failed */
    public C24633t(int i10, List<Bitmap> list, String str, MusicSummaries musicSummaries, InterfaceC21233l<? super MediaEntity, Unit> interfaceC21233l, List<Bitmap> list2, MusicSummaries musicSummaries2, String str2, InterfaceC21222a<Unit> interfaceC21222a) {
        this.f84014a = i10;
        this.f84015b = list;
        this.f84016c = str;
        this.f84017d = musicSummaries;
        this.f84018e = interfaceC21233l;
        this.f84019f = list2;
        this.f84020g = musicSummaries2;
        this.f84021h = str2;
        this.f84022j = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A Card = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(Card, "$this$Card");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(Card) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            float f10 = C24639w.f84031a;
            InterfaceC4280i interfaceC4280iMo8121a = Card.mo8121a(0.6f, true);
            long j10 = C7017y.f23611h;
            C24147m5.m30401a(interfaceC4280iMo8121a, null, j10, 0L, 0.0f, 0.0f, null, C1853i.m3073c(1351474605, true, new C24629r(this.f84014a, this.f84015b, this.f84016c, this.f84017d, this.f84018e), interfaceC25604n2), interfaceC25604n2, 12583296, 122);
            C24147m5.m30401a(Card.mo8121a(0.4f, true), null, j10, 0L, 0.0f, 0.0f, null, C1853i.m3073c(415449366, true, new C24631s(this.f84014a, this.f84019f, this.f84020g, this.f84018e, this.f84021h, this.f84022j), interfaceC25604n2), interfaceC25604n2, 12583296, 122);
        }
        return Unit.f64582a;
    }
}
