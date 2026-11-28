package tc;

import ai.C8541r;
import bi.C10055G;
import bi.C10075n;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.widget.RadioWidgetReceiver;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import mc.AbstractC20638m;
import mc.C20610G;
import mc.C20634i;
import p087E.C0911a;
import p149Gj.C1708A;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p520Z2.AbstractC8116f0;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: tc.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23321g extends AbstractC20638m {

    /* JADX INFO: renamed from: c */
    public static final C23321g f77983c = new C23321g();

    /* JADX INFO: renamed from: d */
    public static final String f77984d = C23321g.class.getSimpleName();

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<String> f77985e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<String> f77986f;

    /* JADX INFO: renamed from: g */
    public static final Class<?> f77987g;

    static {
        AbstractC4310e.a<String> aVarM6545d = C4313h.m6545d("radio-widget-cache");
        f77985e = aVarM6545d;
        f77986f = aVarM6545d;
        f77987g = RadioWidgetReceiver.class;
    }

    @Override // mc.AbstractC20638m
    /* JADX INFO: renamed from: a */
    public final AbstractC4310e.a<String> mo27199a() {
        return f77986f;
    }

    @Override // mc.AbstractC20638m
    /* JADX INFO: renamed from: b */
    public final Class<?> mo27200b() {
        return f77987g;
    }

    @Override // mc.AbstractC20638m
    /* JADX INFO: renamed from: c */
    public final boolean mo27201c() {
        return false;
    }

    @Override // mc.AbstractC20638m
    /* JADX INFO: renamed from: d */
    public final String mo27202d() {
        return f77984d;
    }

    @Override // mc.AbstractC20638m
    /* JADX INFO: renamed from: e */
    public final AbstractC8116f0 mo27203e() {
        return C23318d.f77973c;
    }

    @Override // mc.AbstractC20638m
    /* JADX INFO: renamed from: f */
    public final Object mo27204f(boolean z10, C20634i c20634i) {
        return m29628j(c20634i);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    /* JADX INFO: renamed from: i */
    public final ArrayList m29627i(List list) {
        String title;
        C20610G c20610g;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaEntity mediaEntity = (MediaEntity) it.next();
            String id2 = mediaEntity.getId();
            if (id2 == null || (title = mediaEntity.getTitle()) == null) {
                c20610g = null;
            } else {
                String str = !C1708A.m2860Q(title) ? title : null;
                if (str == null) {
                    c20610g = null;
                } else {
                    c20610g = new C20610G(id2, str, mediaEntity.getImageUrl(), mediaEntity, false, false, null, null);
                }
            }
            if (c20610g != null) {
                arrayList.add(c20610g);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m29628j(AbstractC18775c abstractC18775c) {
        C23320f c23320f;
        MediaEntity[] data;
        if (abstractC18775c instanceof C23320f) {
            c23320f = (C23320f) abstractC18775c;
            int i10 = c23320f.f77982c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c23320f.f77982c = i10 - Integer.MIN_VALUE;
            } else {
                c23320f = new C23320f(this, abstractC18775c);
            }
        } else {
            c23320f = new C23320f(this, abstractC18775c);
        }
        Object objMo30571G = c23320f.f77980a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c23320f.f77982c;
        if (i11 == 0) {
            C8541r.m11034b(objMo30571G);
            Map<String, String> mapM14318o = C10055G.m14318o(new Pair("filter[featured]", "apple-music-live-radio"));
            InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
            c23320f.f77982c = 1;
            objMo30571G = ((C24445Q) interfaceC24474aM1576h).mo30571G("stations", mapM14318o, c23320f);
            if (objMo30571G == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo30571G);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30571G;
        if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
            return null;
        }
        return C10075n.m14379m0(data);
    }
}
