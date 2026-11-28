package U5;

import Nj.C1727u0;
import com.apple.android.music.common.EmojiModel;
import com.apple.android.music.common.views.Z;
import kotlin.Unit;
import p233l0.C5302r0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f22112c;

    public /* synthetic */ P(int i10, int i11, Object obj) {
        this.f22110a = i11;
        this.f22111b = obj;
        this.f22112c = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        int i10 = this.f22112c;
        Object obj2 = this.f22111b;
        switch (this.f22110a) {
            case 0:
                String str = (String) obj2;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("UPDATE workspec SET stop_reason=? WHERE id=?");
                try {
                    cVarJ0.y(1, i10);
                    cVarJ0.J(2, str);
                    cVarJ0.H0();
                    return Unit.f62964a;
                } finally {
                    cVarJ0.close();
                }
            case 1:
                p213k0.a aVar = (p213k0.a) obj;
                p507z1.W w = aVar.f61733e;
                String str2 = (String) obj2;
                if (w != null) {
                    long j10 = w.f86329a;
                    C5302r0.b(aVar, (int) (j10 >> 32), (int) (4294967295L & j10), str2);
                } else {
                    long j11 = aVar.f61732d;
                    int i11 = p507z1.W.f86328c;
                    C5302r0.b(aVar, (int) (j11 >> 32), (int) (4294967295L & j11), str2);
                }
                long j12 = aVar.f61732d;
                int i12 = p507z1.W.f86328c;
                int i13 = (int) (j12 >> 32);
                int iH = p425ui.j.h(i10 > 0 ? (i13 + i10) - 1 : (i13 + i10) - str2.length(), 0, aVar.f61730b.length());
                aVar.f(C1727u0.d(iH, iH));
                return Unit.f62964a;
            default:
                I.X.b keyframes = (I.X.b) obj;
                kotlin.jvm.internal.l.g(keyframes, "$this$keyframes");
                Z z10 = (Z) obj2;
                keyframes.f6689a = z10.f42545k.getMScaleDurationMillis();
                EmojiModel emojiModel = z10.f42545k;
                keyframes.f6690b = emojiModel.getMDelayMillis().get(i10).intValue();
                keyframes.b(0, Float.valueOf(0.0f));
                keyframes.b(emojiModel.getMScaleInDurationMillis(), Float.valueOf(1.0f));
                keyframes.b(760, Float.valueOf(1.0f));
                keyframes.b(930, Float.valueOf(0.0f));
                return Unit.f62964a;
        }
    }

    public /* synthetic */ P(int i10, String str) {
        this.f22110a = 0;
        this.f22112c = i10;
        this.f22111b = str;
    }
}
