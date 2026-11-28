package p424U5;

import com.apple.android.music.common.EmojiModel;
import com.apple.android.music.common.views.C12120Z;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2086X;
import p292Nj.C4130u0;
import p723k0.C19631a;
import p740l0.C20098r0;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p902ui.C23539j;
import p985z1.C25664W;

/* JADX INFO: renamed from: U5.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6632P implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22393a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22394b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f22395c;

    public /* synthetic */ C6632P(int i10, int i11, Object obj) {
        this.f22393a = i11;
        this.f22394b = obj;
        this.f22395c = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        int i10 = this.f22395c;
        Object obj2 = this.f22394b;
        switch (this.f22393a) {
            case 0:
                String str = (String) obj2;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("UPDATE workspec SET stop_reason=? WHERE id=?");
                try {
                    interfaceC21052cMo24558J0.mo13848y(1, i10);
                    interfaceC21052cMo24558J0.mo13840J(2, str);
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Unit.f64582a;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 1:
                C19631a c19631a = (C19631a) obj;
                C25664W c25664w = c19631a.f63335e;
                String str2 = (String) obj2;
                if (c25664w != null) {
                    long j10 = c25664w.f88247a;
                    C20098r0.m26642b(c19631a, (int) (j10 >> 32), (int) (4294967295L & j10), str2);
                } else {
                    long j11 = c19631a.f63334d;
                    int i11 = C25664W.f88246c;
                    C20098r0.m26642b(c19631a, (int) (j11 >> 32), (int) (4294967295L & j11), str2);
                }
                long j12 = c19631a.f63334d;
                int i12 = C25664W.f88246c;
                int i13 = (int) (j12 >> 32);
                int iM29860h = C23539j.m29860h(i10 > 0 ? (i13 + i10) - 1 : (i13 + i10) - str2.length(), 0, c19631a.f63332b.length());
                c19631a.m26200f(C4130u0.m6260d(iM29860h, iM29860h));
                return Unit.f64582a;
            default:
                C2086X.b keyframes = (C2086X.b) obj;
                C19981l.m26525g(keyframes, "$this$keyframes");
                C12120Z c12120z = (C12120Z) obj2;
                keyframes.f6754a = c12120z.f43749k.getMScaleDurationMillis();
                EmojiModel emojiModel = c12120z.f43749k;
                keyframes.f6755b = emojiModel.getMDelayMillis().get(i10).intValue();
                keyframes.m3473b(0, Float.valueOf(0.0f));
                keyframes.m3473b(emojiModel.getMScaleInDurationMillis(), Float.valueOf(1.0f));
                keyframes.m3473b(760, Float.valueOf(1.0f));
                keyframes.m3473b(930, Float.valueOf(0.0f));
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C6632P(int i10, String str) {
        this.f22393a = 0;
        this.f22395c = i10;
        this.f22394b = str;
    }
}
