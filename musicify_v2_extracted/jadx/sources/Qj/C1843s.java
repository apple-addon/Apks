package Qj;

import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec;
import kotlin.Unit;

/* JADX INFO: renamed from: Qj.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1843s implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16208a;

    public /* synthetic */ C1843s(int i10) {
        this.f16208a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f16208a) {
            case 0:
                return Boolean.valueOf(kotlin.jvm.internal.l.c(obj, obj2));
            case 1:
                return AnimationSpec.Companion.createSlide_1v_sKlw$lambda$0((O1.l) obj, (O1.l) obj2);
            case 2:
                ((p236l3.a) obj).f25532a = (String) obj2;
                return Unit.f62964a;
            default:
                return Integer.valueOf(((K1.i) obj2).f9878a);
        }
    }
}
