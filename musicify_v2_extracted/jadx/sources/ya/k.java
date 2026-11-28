package ya;

import androidx.lifecycle.C;
import com.airbnb.epoxy.C3238o;
import com.airbnb.epoxy.c0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.C3882a;
import java.util.LinkedHashMap;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xa.b f85147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f85148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W2 f85149c = new W2();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f85150d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f85151e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3882a f85152f = C3882a.f46318g;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f85153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f85154h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f85155i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements c0 {
        public a() {
        }

        @Override // com.airbnb.epoxy.c0
        public final void a(C3238o result) {
            kotlin.jvm.internal.l.g(result, "result");
            k.this.f85150d.clear();
        }
    }

    public k(Xa.b bVar, C c10) {
        this.f85147a = bVar;
        this.f85148b = c10;
    }

    public final String a(MediaEntity mediaEntity) {
        LinkedHashMap linkedHashMap = this.f85150d;
        Object obj = linkedHashMap.get(mediaEntity != null ? mediaEntity.getId() : null);
        if (obj == null) {
            obj = 0;
        }
        int iIntValue = ((Number) obj).intValue() + 1;
        linkedHashMap.put(mediaEntity != null ? mediaEntity.getId() : null, Integer.valueOf(iIntValue));
        return "entity: " + (mediaEntity != null ? mediaEntity.getId() : null) + "-" + iIntValue;
    }

    public final int b(int i10) {
        int i11 = i10 - this.f85155i;
        if (i11 < 0) {
            return 0;
        }
        return i11;
    }
}
