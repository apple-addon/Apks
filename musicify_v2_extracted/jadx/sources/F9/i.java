package F9;

import C3.C1004w;
import J3.InterfaceC1328b;
import J4.v4;
import android.util.JsonReader;
import com.apple.android.music.model.BaseContentItem;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.IOException;
import java.util.List;
import p326pg.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Dh.g, p326pg.d, C1004w.a, p412u2.f, p521zg.a.InterfaceC0924a {
    public static int d(int i10, int i11, List list) {
        return (list.hashCode() + i10) * i11;
    }

    public static Zf.o e(int i10) {
        return Zf.m.j1(new v4(i10));
    }

    @Override // p521zg.a.InterfaceC0924a
    public Object a(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        byte b10 = 0;
        int iNextInt = 0;
        List listD = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    listD = p521zg.a.d(jsonReader, new k(10));
                    if (listD == null) {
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
        if (b10 == 1 && strNextString != null && listD != null) {
            return new p501yg.r(iNextInt, strNextString, listD);
        }
        StringBuilder sb2 = new StringBuilder();
        if (strNextString == null) {
            sb2.append(" name");
        }
        if ((b10 & 1) == 0) {
            sb2.append(" importance");
        }
        if (listD == null) {
            sb2.append(" frames");
        }
        throw new IllegalStateException(A3.f.d("Missing required properties:", sb2));
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        BaseContentItem baseContentItem;
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj;
        if (lVar == null || lVar.getItemCount() <= 0) {
            baseContentItem = null;
        } else {
            baseContentItem = (BaseContentItem) lVar.getItemAtIndex(0);
            lVar.release();
        }
        return new com.apple.android.mediaservices.utils.b(baseContentItem);
    }

    @Override // p412u2.f
    public boolean b() {
        return false;
    }

    @Override // p326pg.d
    public Object c(v vVar) {
        return TransportRegistrar.lambda$getComponents$2(vVar);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
