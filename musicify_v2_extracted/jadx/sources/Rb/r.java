package Rb;

import F.L;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.social.viewmodel.SocialProfileEditViewModel;
import com.apple.android.music.ui.modal.V;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17034c;

    public /* synthetic */ r(Object obj, int i10, Object obj2) {
        this.f17032a = i10;
        this.f17033b = obj;
        this.f17034c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004d A[LOOP:0: B:7:0x0014->B:17:0x004d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0050 A[SYNTHETIC] */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f17032a) {
            case 0:
                N8.d dVar = (N8.d) this.f17033b;
                if (dVar != null) {
                    dVar.j((String) this.f17034c);
                }
                return Unit.f62964a;
            case 1:
                ((p308oi.a) this.f17033b).invoke();
                ((V) this.f17034c).f50840c.invoke();
                return Unit.f62964a;
            case 2:
                return SocialProfileEditViewModel.commitHandle$lambda$3((String) this.f17034c, (Error) this.f17033b);
            default:
                L l = (L) this.f17033b;
                Object[] objArr = l.f3555b;
                long[] jArr = l.f3554a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j10 = jArr[i10];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j10) < 128) {
                                    ((p506z0.L) this.f17034c).v(objArr[(i10 << 3) + i12]);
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
                return Unit.f62964a;
        }
    }

    public /* synthetic */ r(String str, Error error) {
        this.f17032a = 2;
        this.f17034c = str;
        this.f17033b = error;
    }
}
