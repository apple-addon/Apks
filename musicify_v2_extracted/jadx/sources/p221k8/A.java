package p221k8;

import E1.M;
import J3.C1334e;
import O0.i;
import O1.q;
import Rb.n;
import S.O0;
import android.content.Context;
import android.text.format.DateFormat;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.ExtensionsKt;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DecimalStyle;
import java.time.format.TextStyle;
import java.util.Locale;
import kotlin.Unit;
import p055c9.b;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p446w0.C1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LocalDateTime f61897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f61898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f61899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l<MediaEntity, Unit> f61900d;

    /* JADX WARN: Multi-variable type inference failed */
    public A(LocalDateTime localDateTime, a<Unit> aVar, MediaEntity mediaEntity, l<? super MediaEntity, Unit> lVar) {
        this.f61897a = localDateTime;
        this.f61898b = aVar;
        this.f61899c = mediaEntity;
        this.f61900d = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x014d  */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        String str;
        l<MediaEntity, Unit> lVar;
        boolean zO;
        Object objA;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            LocalDateTime localDateTime = this.f61897a;
            String displayName = localDateTime.getDayOfWeek().getDisplayName(TextStyle.FULL_STANDALONE, Locale.getDefault());
            C4153i c4153i = C4153i.f51285a;
            String str2 = localDateTime.format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(Locale.getDefault(), "MMMM d, yyyy")).withDecimalStyle(DecimalStyle.of(Locale.getDefault())));
            kotlin.jvm.internal.l.f(str2, "format(...)");
            B.b(C1334e.a(str2, " • ", displayName), C4153i.o((Context) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29972b), localDateTime, false), R.drawable.button_icon_calendarbadgeplus, this.f61898b, q.s(interfaceC6988n2, R.string.concert_add_to_calendar), "concert_add_to_calendar_button", interfaceC6988n2, 196992);
            C1.a(ExtensionsKt.b(O0.h(i.a.f14365a, C.f61912a, 0.0f, 2), "concert_details_divider", interfaceC6988n2), M.f(interfaceC6988n2, R.dimen.line_divider_stroke), ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35622I, interfaceC6988n2, 0, 0);
            MediaEntity mediaEntity = this.f61899c;
            Attributes attributes = mediaEntity.getAttributes();
            StructuredAddress structuredAddress = attributes != null ? attributes.getStructuredAddress() : null;
            String address = structuredAddress != null ? structuredAddress.getAddress() : null;
            String city = structuredAddress != null ? structuredAddress.getCity() : null;
            String region = structuredAddress != null ? structuredAddress.getRegion() : null;
            if (address != null && address.length() != 0 && city != null && city.length() != 0 && region != null && region.length() != 0) {
                interfaceC6988n2.P(-955806335);
                city = ExtensionsKt.c(q.r(R.string.formatted_address_city_region, new Object[]{address, city, region}, interfaceC6988n2));
                interfaceC6988n2.J();
            } else if (city == null || city.length() == 0 || region == null || region.length() == 0) {
                interfaceC6988n2.P(-955488244);
                interfaceC6988n2.J();
                if (city == null) {
                    str = region;
                }
                String title = mediaEntity.getTitle();
                interfaceC6988n2.P(-585002139);
                lVar = this.f61900d;
                zO = interfaceC6988n2.O(lVar) | interfaceC6988n2.C(mediaEntity);
                objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new b(lVar, 1, mediaEntity);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                B.b(title, str, R.drawable.button_icon_mappin, (a) objA, q.s(interfaceC6988n2, R.string.concert_open_in_maps), "concert_venue_location_button", interfaceC6988n2, 196992);
            } else {
                interfaceC6988n2.P(-955611438);
                city = ExtensionsKt.c(q.r(R.string.formatted_city_region, new Object[]{city, region}, interfaceC6988n2));
                interfaceC6988n2.J();
            }
            str = city;
            String title2 = mediaEntity.getTitle();
            interfaceC6988n2.P(-585002139);
            lVar = this.f61900d;
            zO = interfaceC6988n2.O(lVar) | interfaceC6988n2.C(mediaEntity);
            objA = interfaceC6988n2.A();
            if (zO) {
                objA = new b(lVar, 1, mediaEntity);
                interfaceC6988n2.t(objA);
            } else {
                objA = new b(lVar, 1, mediaEntity);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            B.b(title2, str, R.drawable.button_icon_mappin, (a) objA, q.s(interfaceC6988n2, R.string.concert_open_in_maps), "concert_venue_location_button", interfaceC6988n2, 196992);
        }
        return Unit.f62964a;
    }
}
