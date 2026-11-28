package p368Rb;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.p586ui.modal.C15402V;
import com.apple.android.music.social.viewmodel.SocialProfileEditViewModel;
import kotlin.Unit;
import p108F.C1185L;
import p282N8.C3932d;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25536L;

/* JADX INFO: renamed from: Rb.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5072r implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17250a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17251b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f17252c;

    public /* synthetic */ C5072r(Object obj, int i10, Object obj2) {
        this.f17250a = i10;
        this.f17251b = obj;
        this.f17252c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004d A[LOOP:0: B:7:0x0014->B:17:0x004d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0050 A[SYNTHETIC] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f17250a) {
            case 0:
                C3932d c3932d = (C3932d) this.f17251b;
                if (c3932d != null) {
                    c3932d.m6037j((String) this.f17252c);
                }
                return Unit.f64582a;
            case 1:
                ((InterfaceC21222a) this.f17251b).invoke();
                ((C15402V) this.f17252c).f52216c.invoke();
                return Unit.f64582a;
            case 2:
                return SocialProfileEditViewModel.commitHandle$lambda$3((String) this.f17252c, (Error) this.f17251b);
            default:
                C1185L c1185l = (C1185L) this.f17251b;
                Object[] objArr = c1185l.f3565b;
                long[] jArr = c1185l.f3564a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j10 = jArr[i10];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j10) < 128) {
                                    ((InterfaceC25536L) this.f17252c).mo31672v(objArr[(i10 << 3) + i12]);
                                }
                                j10 >>= 8;
                            }
                            if (i11 == 8) {
                                if (i10 != length) {
                                    i10++;
                                }
                            }
                        } else if (i10 != length) {
                            i10++;
                        }
                    }
                }
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C5072r(String str, Error error) {
        this.f17250a = 2;
        this.f17252c = str;
        this.f17251b = error;
    }
}
