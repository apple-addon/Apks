package M3;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class g implements Q3.a<g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f12129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12130c;

    public g(String str, List<String> list, boolean z10) {
        this.f12128a = str;
        this.f12129b = Collections.unmodifiableList(list);
        this.f12130c = z10;
    }
}
