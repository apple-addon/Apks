package p388Sa;

import android.text.format.DateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Unit;
import mh.C20699r;
import p803oi.InterfaceC21222a;
import p920w0.C24040Z1;
import p984z0.C25506A0;
import p984z0.C25519E1;

/* JADX INFO: renamed from: Sa.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5807l implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19545a;

    public /* synthetic */ C5807l(int i10) {
        this.f19545a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19545a) {
            case 0:
                return Unit.f64582a;
            case 1:
                return Unit.f64582a;
            case 2:
                return new C25506A0(0);
            case 3:
                return new ArrayList();
            case 4:
                Locale locale = Locale.getDefault();
                return DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(locale, "yyyy"), locale);
            case 5:
                return C20699r.m27265a(false);
            default:
                C25519E1 c25519e1 = C24040Z1.f80620a;
                return Boolean.FALSE;
        }
    }
}
