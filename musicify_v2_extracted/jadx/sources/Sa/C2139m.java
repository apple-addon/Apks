package Sa;

import java.time.format.DateTimeFormatter;
import java.util.Locale;
import kotlin.Unit;
import p446w0.T2;

/* JADX INFO: renamed from: Sa.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2139m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19299a;

    public /* synthetic */ C2139m(int i10) {
        this.f19299a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19299a) {
            case 0:
                return Unit.f62964a;
            case 1:
                return Unit.f62964a;
            case 2:
                return DateTimeFormatter.ofPattern("yyyy", Locale.getDefault());
            default:
                return T2.a.f78605a;
        }
    }
}
