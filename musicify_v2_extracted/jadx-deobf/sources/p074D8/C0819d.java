package p074D8;

import ai.C8541r;
import bi.C10075n;
import bi.C10077p;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.util.LocaleUtil;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p292Nj.InterfaceC4052G;
import p355Qj.C4881o0;
import p731k8.C19754V;
import p803oi.InterfaceC21237p;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;
import p949x8.C24919a;
import p950x9.C25000a2;

/* JADX INFO: renamed from: D8.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.download.v3.lyrics.LyricsDownloader$downloadLyrics$1", m24904f = "LyricsDownloader.kt", m24905l = {67, 73, 79, 88, 91, 93, 101, 105}, m24906m = "invokeSuspend")
public final class C0819d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public String f2764a;

    /* JADX INFO: renamed from: b */
    public String f2765b;

    /* JADX INFO: renamed from: c */
    public int f2766c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0817b f2767d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C0818c f2768e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f2769f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0819d(C0817b c0817b, C0818c c0818c, String str, Continuation<? super C0819d> continuation) {
        super(2, continuation);
        this.f2767d = c0817b;
        this.f2768e = c0818c;
        this.f2769f = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0819d(this.f2767d, this.f2768e, this.f2769f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C0819d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x0103  */
    /* JADX WARN: Code duplicated, block: B:62:0x0145  */
    /* JADX WARN: Code duplicated, block: B:65:0x014c A[Catch: Exception -> 0x001e, TryCatch #0 {Exception -> 0x001e, blocks: (B:8:0x0019, B:14:0x0026, B:63:0x0148, B:65:0x014c, B:68:0x0153, B:71:0x016b), top: B:82:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /* JADX WARN: Code duplicated, block: B:83:0x012e A[EXC_TOP_SPLITTER, PHI: r1 r14
      0x012e: PHI (r1v11 java.lang.String) = (r1v6 java.lang.String), (r1v17 java.lang.String) binds: [B:57:0x012a, B:16:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x012e: PHI (r14v20 java.lang.String) = (r14v9 java.lang.String), (r14v23 java.lang.String) binds: [B:57:0x012a, B:16:0x002b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f4, code lost:
    
        if (r14.emit(r3, r13) == r0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0118, code lost:
    
        if (r14.emit(r3, r13) == r0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0180, code lost:
    
        if (r14.emit(r4, r13) == r0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01a4, code lost:
    
        if (r14.emit(r3, r13) == r0) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13 */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String id2;
        String[] strArr;
        String str;
        String str2;
        MediaApiResponse mediaApiResponse;
        Object objM1464a;
        String str3;
        String str4;
        C4881o0 c4881o0;
        C0818c.a aVar;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        String str5 = this.f2766c;
        C0818c c0818c = this.f2768e;
        try {
            switch (str5) {
                case 0:
                    C8541r.m11034b(obj);
                    C0817b c0817b = this.f2767d;
                    id2 = c0817b.f2756a.getId();
                    InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
                    Locale locale = Locale.getDefault();
                    List<String> systemLyricsScripts = LocaleUtil.getSystemLyricsScripts();
                    if (systemLyricsScripts != null) {
                        List<String> list = systemLyricsScripts;
                        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
                        for (String str6 : list) {
                            arrayList.add(locale.getLanguage() + "-" + str6);
                        }
                        strArr = (String[]) arrayList.toArray(new String[0]);
                        if (strArr == null) {
                            strArr = new String[0];
                        }
                    } else {
                        strArr = new String[0];
                    }
                    String strM31161d = c0817b.f2757b;
                    if (strM31161d != null) {
                        String str7 = id2;
                        str = strM31161d;
                        str2 = str7;
                        this.f2764a = str2;
                        this.f2765b = str;
                        this.f2766c = 4;
                        if (C19754V.m26293f(this) != enumC18475a) {
                            String strM31106b = C24919a.m31106b(str, this.f2769f);
                            C19981l.m26522d(str2);
                            this.f2764a = str2;
                            this.f2765b = null;
                            this.f2766c = 5;
                            objM1464a = C0818c.m1464a(c0818c, strM31106b, str2, this);
                            if (objM1464a != enumC18475a) {
                                str3 = str2;
                                obj = objM1464a;
                                str4 = (String) obj;
                                if (str4 != null) {
                                    c4881o0 = c0818c.f2760b;
                                    C19981l.m26522d(str3);
                                    aVar = new C0818c.a(str3, C0818c.b.SUCCESS, str4);
                                    this.f2764a = str3;
                                    this.f2766c = 6;
                                    if (c4881o0.emit(aVar, this) == enumC18475a) {
                                    }
                                    return Unit.f64582a;
                                }
                                C4881o0 c4881o1 = c0818c.f2760b;
                                C19981l.m26522d(str3);
                                C0818c.a aVar2 = new C0818c.a(str3, C0818c.b.FAILED, null);
                                this.f2764a = str3;
                                this.f2766c = 7;
                            }
                        }
                        break;
                    } else {
                        String string = id2.toString();
                        String[] strArr2 = {LocaleUtil.getSystemLyricsLanguage()};
                        this.f2764a = id2;
                        this.f2766c = 1;
                        obj = ((C24445Q) interfaceC24474aM1576h).m30566D0(string, strArr2, strArr, this);
                        if (obj != enumC18475a) {
                            mediaApiResponse = (MediaApiResponse) obj;
                            if (mediaApiResponse != null && mediaApiResponse.getErrors() == null) {
                                MediaEntity[] data = mediaApiResponse.getData();
                                MediaEntity mediaEntity = data != null ? (MediaEntity) C10075n.m14359S(data) : null;
                                if (mediaEntity == null) {
                                    C4881o0 c4881o2 = c0818c.f2760b;
                                    C19981l.m26522d(id2);
                                    C0818c.a aVar3 = new C0818c.a(id2, C0818c.b.FAILED, null);
                                    this.f2764a = null;
                                    this.f2766c = 3;
                                } else {
                                    strM31161d = C25000a2.m31161d(mediaEntity);
                                    String str8 = id2;
                                    str = strM31161d;
                                    str2 = str8;
                                    this.f2764a = str2;
                                    this.f2765b = str;
                                    this.f2766c = 4;
                                    if (C19754V.m26293f(this) != enumC18475a) {
                                        try {
                                            String strM31106b2 = C24919a.m31106b(str, this.f2769f);
                                            C19981l.m26522d(str2);
                                            this.f2764a = str2;
                                            this.f2765b = null;
                                            this.f2766c = 5;
                                            objM1464a = C0818c.m1464a(c0818c, strM31106b2, str2, this);
                                            if (objM1464a != enumC18475a) {
                                                str3 = str2;
                                                obj = objM1464a;
                                                str4 = (String) obj;
                                                if (str4 != null && str4.length() != 0) {
                                                    c4881o0 = c0818c.f2760b;
                                                    C19981l.m26522d(str3);
                                                    aVar = new C0818c.a(str3, C0818c.b.SUCCESS, str4);
                                                    this.f2764a = str3;
                                                    this.f2766c = 6;
                                                    if (c4881o0.emit(aVar, this) == enumC18475a) {
                                                    }
                                                    return Unit.f64582a;
                                                }
                                                C4881o0 c4881o3 = c0818c.f2760b;
                                                C19981l.m26522d(str3);
                                                C0818c.a aVar4 = new C0818c.a(str3, C0818c.b.FAILED, null);
                                                this.f2764a = str3;
                                                this.f2766c = 7;
                                            }
                                        } catch (Exception e10) {
                                            str5 = str2;
                                            e = e10;
                                            e.getMessage();
                                            C4881o0 c4881o4 = c0818c.f2760b;
                                            C19981l.m26522d(str5);
                                            C0818c.a aVar5 = new C0818c.a(str5, C0818c.b.FAILED, null);
                                            this.f2764a = null;
                                            this.f2765b = null;
                                            this.f2766c = 8;
                                        }
                                    }
                                }
                            } else {
                                C4881o0 c4881o5 = c0818c.f2760b;
                                C19981l.m26522d(id2);
                                C0818c.a aVar6 = new C0818c.a(id2, C0818c.b.FAILED, null);
                                this.f2764a = null;
                                this.f2766c = 2;
                            }
                        }
                        break;
                    }
                    return enumC18475a;
                case 1:
                    id2 = this.f2764a;
                    C8541r.m11034b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (mediaApiResponse != null) {
                        C4881o0 c4881o6 = c0818c.f2760b;
                        C19981l.m26522d(id2);
                        C0818c.a aVar7 = new C0818c.a(id2, C0818c.b.FAILED, null);
                        this.f2764a = null;
                        this.f2766c = 2;
                        break;
                    } else {
                        C4881o0 c4881o7 = c0818c.f2760b;
                        C19981l.m26522d(id2);
                        C0818c.a aVar8 = new C0818c.a(id2, C0818c.b.FAILED, null);
                        this.f2764a = null;
                        this.f2766c = 2;
                        break;
                    }
                    return enumC18475a;
                case 2:
                    C8541r.m11034b(obj);
                    return Unit.f64582a;
                case 3:
                    C8541r.m11034b(obj);
                    return Unit.f64582a;
                case 4:
                    str = this.f2765b;
                    String str9 = this.f2764a;
                    C8541r.m11034b(obj);
                    str2 = str9;
                    String strM31106b3 = C24919a.m31106b(str, this.f2769f);
                    C19981l.m26522d(str2);
                    this.f2764a = str2;
                    this.f2765b = null;
                    this.f2766c = 5;
                    objM1464a = C0818c.m1464a(c0818c, strM31106b3, str2, this);
                    if (objM1464a != enumC18475a) {
                        str3 = str2;
                        obj = objM1464a;
                        str4 = (String) obj;
                        if (str4 != null) {
                            c4881o0 = c0818c.f2760b;
                            C19981l.m26522d(str3);
                            aVar = new C0818c.a(str3, C0818c.b.SUCCESS, str4);
                            this.f2764a = str3;
                            this.f2766c = 6;
                            if (c4881o0.emit(aVar, this) == enumC18475a) {
                            }
                            return Unit.f64582a;
                        }
                        C4881o0 c4881o8 = c0818c.f2760b;
                        C19981l.m26522d(str3);
                        C0818c.a aVar9 = new C0818c.a(str3, C0818c.b.FAILED, null);
                        this.f2764a = str3;
                        this.f2766c = 7;
                        break;
                    }
                    return enumC18475a;
                case 5:
                    str3 = this.f2764a;
                    C8541r.m11034b(obj);
                    str4 = (String) obj;
                    if (str4 != null) {
                        c4881o0 = c0818c.f2760b;
                        C19981l.m26522d(str3);
                        aVar = new C0818c.a(str3, C0818c.b.SUCCESS, str4);
                        this.f2764a = str3;
                        this.f2766c = 6;
                        if (c4881o0.emit(aVar, this) == enumC18475a) {
                            return enumC18475a;
                        }
                        return Unit.f64582a;
                    }
                    C4881o0 c4881o9 = c0818c.f2760b;
                    C19981l.m26522d(str3);
                    C0818c.a aVar10 = new C0818c.a(str3, C0818c.b.FAILED, null);
                    this.f2764a = str3;
                    this.f2766c = 7;
                    break;
                case 6:
                    String str10 = this.f2764a;
                    C8541r.m11034b(obj);
                    return Unit.f64582a;
                case 7:
                    String str11 = this.f2764a;
                    C8541r.m11034b(obj);
                    return Unit.f64582a;
                case 8:
                    C8541r.m11034b(obj);
                    return Unit.f64582a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e11) {
            e = e11;
        }
    }
}
