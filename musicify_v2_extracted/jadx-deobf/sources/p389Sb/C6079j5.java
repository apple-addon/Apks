package p389Sb;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import java.util.Set;
import kotlin.Unit;
import p292Nj.C4060K;
import p803oi.InterfaceC21222a;
import p881t8.EnumC23303d;
import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: Sb.j5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6079j5 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20522a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f20523b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20524c;

    public /* synthetic */ C6079j5(Object obj, float f10, int i10) {
        this.f20522a = i10;
        this.f20524c = obj;
        this.f20523b = f10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        float f10 = this.f20523b;
        Object obj = this.f20524c;
        switch (this.f20522a) {
            case 0:
                Set<EnumC23303d> set = C6072i5.f20474o;
                C6072i5 c6072i5 = (C6072i5) obj;
                MediaEntity mediaEntityM8415f = c6072i5.m8415f();
                if (mediaEntityM8415f == null) {
                    return Unit.f64582a;
                }
                Attributes attributes = mediaEntityM8415f.getAttributes();
                if (attributes != null) {
                    attributes.setDownloadProgress(Float.valueOf(f10));
                }
                c6072i5.m8422m(f10);
                return Unit.f64582a;
            default:
                float fFloatValue = ((Number) ((InterfaceC25516D1) obj).getValue()).floatValue();
                float fM6150b = 1.0f;
                if (fFloatValue != Float.MAX_VALUE) {
                    fM6150b = fFloatValue <= 0.0f ? 0.0f : 1.0f - C4060K.m6150b(fFloatValue / f10, 100.0f);
                }
                return Float.valueOf(fM6150b);
        }
    }
}
