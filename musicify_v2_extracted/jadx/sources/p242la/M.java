package p242la;

import N8.d;
import U.InterfaceC2404d;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.profiles2.ArtistViewModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.a;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f63634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f63635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map<String, Boolean> f63636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArtistViewModel f63637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f63638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f63639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f63640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f63641h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C5328d f63642j;

    public M(d dVar, MediaEntity mediaEntity, Map<String, Boolean> map, ArtistViewModel artistViewModel, String str, String str2, String str3, a<Unit> aVar, C5328d c5328d) {
        this.f63634a = dVar;
        this.f63635b = mediaEntity;
        this.f63636c = map;
        this.f63637d = artistViewModel;
        this.f63638e = str;
        this.f63639f = str2;
        this.f63640g = str3;
        this.f63641h = aVar;
        this.f63642j = c5328d;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            I.d(this.f63634a, this.f63635b, this.f63636c, interfaceC6988n2, 0);
            I.h(this.f63637d, this.f63635b, this.f63638e, this.f63639f, this.f63640g, this.f63641h, this.f63642j, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
