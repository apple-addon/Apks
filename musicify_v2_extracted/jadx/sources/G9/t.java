package G9;

import com.apple.android.music.mediaapi.models.anthem.Edits;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends com.apple.android.medialibrary.playlist.events.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K9.b f5223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<c> f5224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<Edits> f5225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final K6.b f5228g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(K9.b responseType, List<c> list, ArrayList<Edits> arrayList, String str, String str2, K6.b bVar) {
        super(com.apple.android.medialibrary.playlist.events.f.a.ANTHEM);
        kotlin.jvm.internal.l.g(responseType, "responseType");
        this.f5223b = responseType;
        this.f5224c = list;
        this.f5225d = arrayList;
        this.f5226e = str;
        this.f5227f = str2;
        this.f5228g = bVar;
    }
}
