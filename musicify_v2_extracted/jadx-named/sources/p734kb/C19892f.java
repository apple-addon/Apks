package p734kb;

import com.apple.android.music.model.serialization.GsonFactory;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p270Mh.C3747a;
import p270Mh.C3759m;
import p979yh.C25431a;

/* JADX INFO: renamed from: kb.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19892f {

    /* JADX INFO: renamed from: a */
    public static final Gson f64339a = GsonFactory.createGson();

    /* JADX INFO: renamed from: a */
    public static final C3759m m26350a(String url, HashMap map, Map map2, Class responseClass) {
        C19981l.m26525g(url, "url");
        C19981l.m26525g(responseClass, "responseClass");
        return new C3747a(new C19889c(url, map, map2, responseClass)).m32294i(C25431a.m31570a());
    }
}
