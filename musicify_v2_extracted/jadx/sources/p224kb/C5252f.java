package p224kb;

import Mh.a;
import Mh.m;
import com.apple.android.music.model.serialization.GsonFactory;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: kb.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5252f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Gson f62724a = GsonFactory.createGson();

    public static final m a(String url, HashMap map, Map map2, Class responseClass) {
        l.g(url, "url");
        l.g(responseClass, "responseClass");
        return new a(new C5249c(url, map, map2, responseClass)).i(p502yh.a.a());
    }
}
