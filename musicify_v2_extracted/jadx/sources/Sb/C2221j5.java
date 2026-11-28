package Sb;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: renamed from: Sb.j5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2221j5 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f20262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f20263c;

    public /* synthetic */ C2221j5(Object obj, float f10, int i10) {
        this.f20261a = i10;
        this.f20263c = obj;
        this.f20262b = f10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        float f10 = this.f20262b;
        Object obj = this.f20263c;
        switch (this.f20261a) {
            case 0:
                Set<p398t8.d> set = C2214i5.f20215o;
                C2214i5 c2214i5 = (C2214i5) obj;
                MediaEntity mediaEntityF = c2214i5.f();
                if (mediaEntityF == null) {
                    return Unit.f62964a;
                }
                Attributes attributes = mediaEntityF.getAttributes();
                if (attributes != null) {
                    attributes.setDownloadProgress(Float.valueOf(f10));
                }
                c2214i5.m(f10);
                return Unit.f62964a;
            default:
                float fFloatValue = ((Number) ((p506z0.D1) obj).getValue()).floatValue();
                float fB = 1.0f;
                if (fFloatValue != Float.MAX_VALUE) {
                    fB = fFloatValue <= 0.0f ? 0.0f : 1.0f - Nj.K.b(fFloatValue / f10, 100.0f);
                }
                return Float.valueOf(fB);
        }
    }
}
