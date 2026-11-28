package Sa;

import android.text.format.DateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Unit;
import p446w0.Z1;
import p506z0.A0;
import p506z0.E1;

/* JADX INFO: renamed from: Sa.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2138l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19298a;

    public /* synthetic */ C2138l(int i10) {
        this.f19298a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19298a) {
            case 0:
                return Unit.f62964a;
            case 1:
                return Unit.f62964a;
            case 2:
                return new A0(0);
            case 3:
                return new ArrayList();
            case 4:
                Locale locale = Locale.getDefault();
                return DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(locale, "yyyy"), locale);
            case 5:
                return p268mh.r.a(false);
            default:
                E1 e10 = Z1.f78833a;
                return Boolean.FALSE;
        }
    }
}
