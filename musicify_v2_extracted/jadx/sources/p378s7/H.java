package p378s7;

import O0.i;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.q;
import p411u1.c;
import p446w0.R1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H implements q<String, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f75343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f75344b;

    public H(long j10, i iVar) {
        this.f75343a = iVar;
        this.f75344b = j10;
    }

    @Override // p308oi.q
    public final Unit invoke(String str, InterfaceC6988n interfaceC6988n, Integer num) {
        String it = str;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(it, "it");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            R1.b(c.a(R.drawable.playlist_editing_music_sparkles, interfaceC6988n2, 0), null, this.f75343a, this.f75344b, interfaceC6988n2, 8, 0);
        }
        return Unit.f62964a;
    }
}
