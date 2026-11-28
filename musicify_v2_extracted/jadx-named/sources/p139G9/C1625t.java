package p139G9;

import com.apple.android.medialibrary.playlist.events.C10512f;
import com.apple.android.music.mediaapi.models.anthem.Edits;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p219K6.C3241b;
import p222K9.EnumC3245b;

/* JADX INFO: renamed from: G9.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1625t extends C10512f {

    /* JADX INFO: renamed from: b */
    public final EnumC3245b f5261b;

    /* JADX INFO: renamed from: c */
    public final List<C1608c> f5262c;

    /* JADX INFO: renamed from: d */
    public final ArrayList<Edits> f5263d;

    /* JADX INFO: renamed from: e */
    public final String f5264e;

    /* JADX INFO: renamed from: f */
    public final String f5265f;

    /* JADX INFO: renamed from: g */
    public final C3241b f5266g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1625t(EnumC3245b responseType, List<C1608c> list, ArrayList<Edits> arrayList, String str, String str2, C3241b c3241b) {
        super(C10512f.a.ANTHEM);
        C19981l.m26525g(responseType, "responseType");
        this.f5261b = responseType;
        this.f5262c = list;
        this.f5263d = arrayList;
        this.f5264e = str;
        this.f5265f = str2;
        this.f5266g = c3241b;
    }
}
