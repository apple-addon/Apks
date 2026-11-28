package p869s7;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21238q;
import p888u1.C23398c;
import p920w0.C23984R1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: s7.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23090H implements InterfaceC21238q<String, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f77071a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f77072b;

    public C23090H(long j10, InterfaceC4280i interfaceC4280i) {
        this.f77071a = interfaceC4280i;
        this.f77072b = j10;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(String str, InterfaceC25604n interfaceC25604n, Integer num) {
        String it = str;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(it, "it");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C23984R1.m30321b(C23398c.m29691a(R.drawable.playlist_editing_music_sparkles, interfaceC25604n2, 0), null, this.f77071a, this.f77072b, interfaceC25604n2, 8, 0);
        }
        return Unit.f64582a;
    }
}
