package p118F9;

import android.util.JsonReader;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.model.BaseContentItem;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.IOException;
import java.util.List;
import p003A3.C0051f;
import p047C3.C0549w;
import p083Dh.InterfaceC0875g;
import p195J3.InterfaceC2489b;
import p196J4.C2799v4;
import p533Zf.C8293m;
import p533Zf.C8295o;
import p889u2.InterfaceC23407f;
import p978yg.C25422r;
import p999zg.C25914a;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: F9.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1363i implements InterfaceC0875g, InterfaceC21642d, C0549w.a, InterfaceC23407f, C25914a.a {
    /* JADX INFO: renamed from: d */
    public static int m2293d(int i10, int i11, List list) {
        return (list.hashCode() + i10) * i11;
    }

    /* JADX INFO: renamed from: e */
    public static C8295o m2294e(int i10) {
        return C8293m.m10849j1(new C2799v4(i10));
    }

    @Override // p999zg.C25914a.a
    /* JADX INFO: renamed from: a */
    public Object mo2289a(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        byte b10 = 0;
        int iNextInt = 0;
        List listM32258d = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    listM32258d = C25914a.m32258d(jsonReader, new C1365k(10));
                    if (listM32258d == null) {
                        throw new NullPointerException("Null frames");
                    }
                    break;
                    break;
                case "name":
                    strNextString = jsonReader.nextString();
                    if (strNextString == null) {
                        throw new NullPointerException("Null name");
                    }
                    break;
                    break;
                case "importance":
                    iNextInt = jsonReader.nextInt();
                    b10 = (byte) (b10 | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (b10 == 1 && strNextString != null && listM32258d != null) {
            return new C25422r(iNextInt, strNextString, listM32258d);
        }
        StringBuilder sb2 = new StringBuilder();
        if (strNextString == null) {
            sb2.append(" name");
        }
        if ((b10 & 1) == 0) {
            sb2.append(" importance");
        }
        if (listM32258d == null) {
            sb2.append(" frames");
        }
        throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        BaseContentItem baseContentItem;
        AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
        if (abstractC10525l == null || abstractC10525l.getItemCount() <= 0) {
            baseContentItem = null;
        } else {
            baseContentItem = (BaseContentItem) abstractC10525l.getItemAtIndex(0);
            abstractC10525l.release();
        }
        return new C10530b(baseContentItem);
    }

    @Override // p889u2.InterfaceC23407f
    /* JADX INFO: renamed from: b */
    public boolean mo2295b() {
        return false;
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        return TransportRegistrar.lambda$getComponents$2(c21660v);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
