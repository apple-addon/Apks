package p115F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.C10527n;
import java.util.Objects;
import p000A.C0001b;
import p006A6.C0076b;
import p1000zh.InterfaceC25929o;
import p136G6.InterfaceC1568g;
import p280N6.InterfaceC3919g;

/* JADX INFO: renamed from: F6.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1305o extends AbstractC1304n<C10527n> {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f3955j = 0;

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f3956f;

    /* JADX INFO: renamed from: g */
    public final String f3957g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC3919g f3958h;

    /* JADX INFO: renamed from: i */
    public final MediaLibrary.EnumC10500e f3959i;

    public C1305o(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, String str, InterfaceC3919g interfaceC3919g, C10503a c10503a, int i10, MediaLibrary.EnumC10500e enumC10500e) {
        super(i10, "o", c10503a);
        this.f3956f = sVMediaLibraryPtr;
        this.f3957g = str;
        this.f3958h = interfaceC3919g;
        this.f3959i = enumC10500e;
    }

    @Override // p115F6.AbstractC1304n
    /* JADX INFO: renamed from: t */
    public final void mo2247t(InterfaceC25929o<? super C10527n> interfaceC25929o) {
        InterfaceC1568g interfaceC1568g = this.f3953c;
        String str = this.f3957g;
        MediaLibrary.EnumC10500e enumC10500e = this.f3959i;
        try {
            SVQueryResultsNativeVector sVQueryResultsNativeVectorSearchForPattern = this.f3956f.get().searchForPattern(str, enumC10500e.m15108e(), this.f3958h.mo5988i());
            if (sVQueryResultsNativeVectorSearchForPattern == null) {
                MediaLibrary.MediaLibraryState mediaLibraryStateState = interfaceC1568g.state();
                Objects.toString(enumC10500e);
                Objects.toString(mediaLibraryStateState);
                interfaceC25929o.onError(new C0076b("searchForPattern returned null vector"));
                return;
            }
            sVQueryResultsNativeVectorSearchForPattern.size();
            C10527n c10527n = new C10527n();
            c10527n.f38427b = sVQueryResultsNativeVectorSearchForPattern;
            c10527n.f38426a = str;
            m1455r(interfaceC25929o, c10527n, null);
        } catch (Throwable th2) {
            MediaLibrary.MediaLibraryState mediaLibraryStateState2 = interfaceC1568g.state();
            Objects.toString(enumC10500e);
            Objects.toString(mediaLibraryStateState2);
            interfaceC25929o.onError(new C0076b(C0001b.m5e("searchForPattern failed: ", th2.getMessage())));
        }
    }
}
