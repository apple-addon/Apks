package p731k8;

import android.content.Context;
import android.text.format.DateFormat;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DecimalStyle;
import java.time.format.TextStyle;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p195J3.C2495e;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p568bc.C9916a;
import p580c9.C10161b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23880C1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19692A implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LocalDateTime f63501a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Unit> f63502b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f63503c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l<MediaEntity, Unit> f63504d;

    /* JADX WARN: Multi-variable type inference failed */
    public C19692A(LocalDateTime localDateTime, InterfaceC21222a<Unit> interfaceC21222a, MediaEntity mediaEntity, InterfaceC21233l<? super MediaEntity, Unit> interfaceC21233l) {
        this.f63501a = localDateTime;
        this.f63502b = interfaceC21222a;
        this.f63503c = mediaEntity;
        this.f63504d = interfaceC21233l;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x014d  */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        String str;
        InterfaceC21233l<MediaEntity, Unit> interfaceC21233l;
        boolean zMo31809O;
        Object objMo31795A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            LocalDateTime localDateTime = this.f63501a;
            String displayName = localDateTime.getDayOfWeek().getDisplayName(TextStyle.FULL_STANDALONE, Locale.getDefault());
            C15564i c15564i = C15564i.f52666a;
            String str2 = localDateTime.format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(Locale.getDefault(), "MMMM d, yyyy")).withDecimalStyle(DecimalStyle.of(Locale.getDefault())));
            C19981l.m26524f(str2, "format(...)");
            C19695B.m26277b(C2495e.m3980a(str2, " • ", displayName), C15564i.m19432o((Context) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30409b), localDateTime, false), R.drawable.button_icon_calendarbadgeplus, this.f63502b, C4303q.m6520s(interfaceC25604n2, R.string.concert_add_to_calendar), "concert_add_to_calendar_button", interfaceC25604n2, 196992);
            C23880C1.m30274a(ExtensionsKt.m19296b(C5550O0.m8150h(InterfaceC4280i.a.f14547a, C19698C.f63516a, 0.0f, 2), "concert_details_divider", interfaceC25604n2), C0953M.m1665f(interfaceC25604n2, R.dimen.line_divider_stroke), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36169I, interfaceC25604n2, 0, 0);
            MediaEntity mediaEntity = this.f63503c;
            Attributes attributes = mediaEntity.getAttributes();
            StructuredAddress structuredAddress = attributes != null ? attributes.getStructuredAddress() : null;
            String address = structuredAddress != null ? structuredAddress.getAddress() : null;
            String city = structuredAddress != null ? structuredAddress.getCity() : null;
            String region = structuredAddress != null ? structuredAddress.getRegion() : null;
            if (address != null && address.length() != 0 && city != null && city.length() != 0 && region != null && region.length() != 0) {
                interfaceC25604n2.mo31810P(-955806335);
                city = ExtensionsKt.m19297c(C4303q.m6519r(R.string.formatted_address_city_region, new Object[]{address, city, region}, interfaceC25604n2));
                interfaceC25604n2.mo31804J();
            } else if (city == null || city.length() == 0 || region == null || region.length() == 0) {
                interfaceC25604n2.mo31810P(-955488244);
                interfaceC25604n2.mo31804J();
                if (city == null) {
                    str = region;
                }
                String title = mediaEntity.getTitle();
                interfaceC25604n2.mo31810P(-585002139);
                interfaceC21233l = this.f63504d;
                zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31797C(mediaEntity);
                objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C10161b(interfaceC21233l, 1, mediaEntity);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C19695B.m26277b(title, str, R.drawable.button_icon_mappin, (InterfaceC21222a) objMo31795A, C4303q.m6520s(interfaceC25604n2, R.string.concert_open_in_maps), "concert_venue_location_button", interfaceC25604n2, 196992);
            } else {
                interfaceC25604n2.mo31810P(-955611438);
                city = ExtensionsKt.m19297c(C4303q.m6519r(R.string.formatted_city_region, new Object[]{city, region}, interfaceC25604n2));
                interfaceC25604n2.mo31804J();
            }
            str = city;
            String title2 = mediaEntity.getTitle();
            interfaceC25604n2.mo31810P(-585002139);
            interfaceC21233l = this.f63504d;
            zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31797C(mediaEntity);
            objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O) {
                objMo31795A = new C10161b(interfaceC21233l, 1, mediaEntity);
                interfaceC25604n2.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C10161b(interfaceC21233l, 1, mediaEntity);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C19695B.m26277b(title2, str, R.drawable.button_icon_mappin, (InterfaceC21222a) objMo31795A, C4303q.m6520s(interfaceC25604n2, R.string.concert_open_in_maps), "concert_venue_location_button", interfaceC25604n2, 196992);
        }
        return Unit.f64582a;
    }
}
