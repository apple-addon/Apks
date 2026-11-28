package com.apple.android.music.utils;

import Gj.C1150b;
import H.C1151a;
import J3.C1334e;
import J3.C1362t;
import Nj.C1699g;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Rb.C1879h;
import Rb.C1880i;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.text.format.DateFormat;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.TvEpisode;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.shows.ShowAgeGateRatingDialog;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.google.android.gms.internal.measurement.C4609h0;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.DecimalStyle;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5258b;
import p202ja.C5105b;
import p206je.C5158e;
import p206je.C5159f;

/* JADX INFO: renamed from: com.apple.android.music.utils.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4153i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4153i f51285a = new C4153i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f51286b = C4153i.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile C4165o f51287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f51288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f51289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f51290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f51291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile a<String> f51292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p020ai.t f51293i;

    /* JADX INFO: renamed from: com.apple.android.music.utils.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f51294a;

        public a(String str) {
            this.f51294a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.l.c(this.f51294a, ((a) obj).f51294a);
        }

        public final int hashCode() {
            String str = this.f51294a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return "Box(value=" + ((Object) this.f51294a) + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.utils.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b ADD;
        public static final b DOWNLOAD;
        public static final b PLAY;

        static {
            b bVar = new b("ADD", 0);
            ADD = bVar;
            b bVar2 = new b("DOWNLOAD", 1);
            DOWNLOAD = bVar2;
            b bVar3 = new b("PLAY", 2);
            PLAY = bVar3;
            b[] bVarArr = {bVar, bVar2, bVar3};
            $VALUES = bVarArr;
            $ENTRIES = C4609h0.e(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51295a;

        static {
            int[] iArr = new int[A0.values().length];
            try {
                iArr[A0.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[A0.FILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[A0.REMOVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[A0.NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[A0.CANCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[b.values().length];
            try {
                iArr2[b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[b.PLAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[b.DOWNLOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            f51295a = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.i$d */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.AppUtil$cipOfferProductCodeCollector$2$1", f = "AppUtil.kt", l = {1987}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51296a;

        /* JADX INFO: renamed from: com.apple.android.music.utils.i$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<T> f51297a = new a<>();

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                String str = (String) obj;
                synchronized (C4153i.f51285a) {
                    C4153i.f51292h = new a<>(str);
                }
                return Unit.f62964a;
            }
        }

        public d() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f51296a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                p202ja.a1.f60659a.getClass();
                InterfaceC1832g interfaceC1832gA = p202ja.a1.a();
                InterfaceC1833h interfaceC1833h = a.f51297a;
                this.f51296a = 1;
                Object objCollect = interfaceC1832gA.collect(new ja.c1.a(interfaceC1833h), this);
                if (objCollect != p129fi.a.COROUTINE_SUSPENDED) {
                    objCollect = Unit.f62964a;
                }
                if (objCollect == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    static {
        Pattern patternCompile = Pattern.compile("[\\p{P}\\p{S}\\p{C}\\p{N}]+");
        kotlin.jvm.internal.l.f(patternCompile, "compile(...)");
        f51288d = patternCompile;
        Pattern patternCompile2 = Pattern.compile("\\p{Z}+");
        kotlin.jvm.internal.l.f(patternCompile2, "compile(...)");
        f51289e = patternCompile2;
        Pattern patternCompile3 = Pattern.compile("\\s+(?:[JS]R|I{1,3}|I[VX]|VI{0,3})$");
        kotlin.jvm.internal.l.f(patternCompile3, "compile(...)");
        f51290f = patternCompile3;
        Pattern patternCompile4 = Pattern.compile("^(\\p{L})[^\\s]*(?:\\s+(?:\\p{L}+\\s+(?=\\p{L}))?(?:(\\p{L})\\p{L}*)?)?$");
        kotlin.jvm.internal.l.f(patternCompile4, "compile(...)");
        f51291g = patternCompile4;
        p020ai.l.b(new C1879h(4));
        f51293i = p020ai.l.b(new C1880i(6));
    }

    public static final void A(Context context, boolean z10) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.c();
        if (D1.v.e().a().isLoggedIn()) {
            if (((p262mb.b) Oc.c.h().f()).h(AppleMusicApplication.a.a())) {
                Map mapS = p042bi.H.s(new Pair("enabled", String.valueOf(z10)), new Pair("mode", String.valueOf(1)));
                Xj.c cVar = Nj.Y.f13596a;
                H.a("AppleMusicApplication", Xj.b.f26480b, new com.apple.android.music.F(mapS, null));
            }
        }
        PushNotificationsHandler.sendNotificationAllowExplicitRequest(context, z10);
        p202ja.L0.g(z10);
        MediaPlaybackPreferences.getInstance().setExplicitContentAllowed(z10);
        D1.v.e().e().setExplicitContentState(!z10, D1.v.e().a().dsid());
    }

    public static void B(androidx.lifecycle.H h3, Object obj) {
        kotlin.jvm.internal.l.g(h3, "<this>");
        if (!(h3 instanceof MutableLiveData)) {
            Objects.toString(obj);
        } else if (kotlin.jvm.internal.l.c(Looper.myLooper(), Looper.getMainLooper())) {
            ((MutableLiveData) h3).setValue(obj);
        } else {
            ((MutableLiveData) h3).postValue(obj);
        }
    }

    public static final void C(BaseActivity context, final p108ei.g gVar, String str) {
        kotlin.jvm.internal.l.g(context, "context");
        ArrayList<C3368b.d> arrayList = new ArrayList<>(2);
        arrayList.add(new C3368b.d(context.getString(R.string.cancel), new View.OnClickListener() { // from class: com.apple.android.music.utils.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gVar.resumeWith(Boolean.FALSE);
            }
        }));
        C3368b.c cVarD = I6.P.d(arrayList, new C3368b.d(context.getString(R.string.continue_button), new p009a7.c(gVar, 1)));
        cVarD.f40224b = str;
        cVarD.f40225c = arrayList;
        C3368b.e eVar = C3368b.e.HORIZONTAL;
        if (eVar != null) {
            cVarD.f40228f = eVar;
        }
        cVarD.f40226d = false;
        C3368b.e1(cVarD).show(context.M(), "b");
    }

    public static void D(Context context, b bVar) {
        String strB;
        String strB2;
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB != null && bagConfigB.getIsExplicitAgeVerificationRequired() && !p202ja.L0.e()) {
            if (context instanceof BaseActivity) {
                BaseActivity baseActivity = (BaseActivity) context;
                K0 k10 = new K0("korAgeVerificationUrl");
                k10.f51143c = baseActivity.x0();
                baseActivity.q0(k10);
                return;
            }
            return;
        }
        com.apple.android.music.settings.fragment.p pVar = new com.apple.android.music.settings.fragment.p(context, new J4.U(bagConfigB));
        int[] iArr = c.f51295a;
        int i10 = iArr[bVar.ordinal()];
        if (i10 == 1) {
            strB = H4.a.b(R.string.add_explicit_container_with_content_restriction_title, context, "getString(...)");
        } else if (i10 != 2) {
            strB = i10 != 3 ? H4.a.b(R.string.explicit_dialog_title_first_launch, context, "getString(...)") : H4.a.b(R.string.download_explicit_container_with_content_restriction_title, context, "getString(...)");
        } else {
            strB = H4.a.b(R.string.play_explicit_container_with_content_restriction_title, context, "getString(...)");
        }
        if (p202ja.U.c() || !kotlin.jvm.internal.l.c((String) p202ja.L0.a().d(p202ja.L0.f60511e, "-1"), "-1")) {
            int i11 = iArr[bVar.ordinal()];
            if (i11 == 1) {
                strB2 = H4.a.b(R.string.add_explicit_container_with_content_restriction_message_with_pin, context, "getString(...)");
            } else if (i11 != 2) {
                strB2 = i11 != 3 ? H4.a.b(R.string.explicit_dialog_desc_first_launch, context, "getString(...)") : H4.a.b(R.string.download_explicit_container_with_content_restriction_action_with_pin, context, "getString(...)");
            } else {
                strB2 = H4.a.b(R.string.play_explicit_container_with_content_restriction_action_with_pin, context, "getString(...)");
            }
        } else {
            int i12 = iArr[bVar.ordinal()];
            if (i12 == 1) {
                strB2 = H4.a.b(R.string.add_explicit_container_with_content_restriction_message_without_pin, context, "getString(...)");
            } else if (i12 != 2) {
                strB2 = i12 != 3 ? H4.a.b(R.string.explicit_dialog_desc_first_launch, context, "getString(...)") : H4.a.b(R.string.download_explicit_container_with_content_restriction_action_without_pin, context, "getString(...)");
            } else {
                strB2 = H4.a.b(R.string.play_explicit_container_with_content_restriction_action_without_pin, context, "getString(...)");
            }
        }
        pVar.f40223a = strB;
        pVar.f40224b = strB2;
        BaseActivity baseActivityJ = D1.v.j(context);
        if (baseActivityJ != null) {
            pVar.a().show(baseActivityJ.M(), "b");
        }
    }

    public static void E(Context context, boolean z10) {
        String string;
        String string2;
        com.apple.android.music.settings.fragment.p pVar = new com.apple.android.music.settings.fragment.p(context, new C1362t());
        if (z10) {
            string = context.getResources().getString(R.string.show_download_explicit_container_with_content_restriction_title);
            string2 = context.getResources().getString(R.string.show_download_explicit_container_with_content_restriction_action_with_pin);
        } else {
            string = context.getResources().getString(R.string.show_play_explicit_container_with_content_restriction_title);
            string2 = context.getResources().getString(R.string.show_play_explicit_container_with_content_restriction_action_with_pin);
        }
        pVar.f40223a = string;
        pVar.f40224b = string2;
        C3368b c3368bA = pVar.a();
        kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.apple.android.music.common.activity.BaseActivity");
        c3368bA.show(((BaseActivity) context).M(), "b");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object F(String str, String str2, Continuation continuation) {
        C4169q c4169q;
        if (continuation instanceof C4169q) {
            c4169q = (C4169q) continuation;
            int i10 = c4169q.f51396b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4169q.f51396b = i10 - Integer.MIN_VALUE;
            } else {
                c4169q = new C4169q(continuation);
            }
        } else {
            c4169q = new C4169q(continuation);
        }
        Object objF = c4169q.f51395a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c4169q.f51396b;
        try {
            if (i11 == 0) {
                p020ai.r.b(objF);
                Xj.c cVar = Nj.Y.f13596a;
                Xj.b bVar = Xj.b.f26480b;
                r rVar = new r(str, str2, null);
                c4169q.f51396b = 1;
                objF = C1699g.f(bVar, rVar, c4169q);
                if (objF == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(objF);
            }
            return (String) objF;
        } catch (IOException unused) {
            return null;
        }
    }

    public static final String G(String folderPath) {
        kotlin.jvm.internal.l.g(folderPath, "folderPath");
        try {
            String strConcat = folderPath.concat(".zip");
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(strConcat)));
            byte[] bArr = new byte[80000];
            File file = new File(folderPath);
            File[] fileArrListFiles = file.listFiles();
            file.getName();
            if (fileArrListFiles == null) {
                return null;
            }
            C5258b c5258bS = D1.c.s(fileArrListFiles);
            while (c5258bS.hasNext()) {
                File file2 = (File) c5258bS.next();
                if (file2.isDirectory()) {
                    file2.getAbsolutePath();
                } else {
                    file2.getName();
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream, 80000);
                    zipOutputStream.putNextEntry(new ZipEntry(file2.getName()));
                    while (true) {
                        int i10 = bufferedInputStream.read(bArr, 0, 80000);
                        if (i10 == -1) {
                            break;
                        }
                        zipOutputStream.write(bArr, 0, i10);
                    }
                    zipOutputStream.closeEntry();
                    fileInputStream.close();
                }
            }
            zipOutputStream.close();
            return strConcat;
        } catch (IOException unused) {
            return null;
        }
    }

    public static String a() {
        return Character.toUpperCase("mix".charAt(0)) + "ix";
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x01f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:115:0x020b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0214  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b4 A[PHI: r2 r10 r11 r12 r13
      0x00b4: PHI (r2v15 com.apple.android.music.model.CollectionItemView) = (r2v14 com.apple.android.music.model.CollectionItemView), (r2v21 com.apple.android.music.model.CollectionItemView) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r10v5 int) = (r10v4 int), (r10v10 int) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r11v3 android.content.Context) = (r11v2 android.content.Context), (r11v17 android.content.Context) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r12v3 boolean) = (r12v2 boolean), (r12v9 boolean) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r13v3 boolean) = (r13v2 boolean), (r13v9 boolean) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6 A[PHI: r2 r10 r11 r12 r13
      0x00b6: PHI (r2v20 com.apple.android.music.model.CollectionItemView) = (r2v14 com.apple.android.music.model.CollectionItemView), (r2v21 com.apple.android.music.model.CollectionItemView) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x00b6: PHI (r10v9 int) = (r10v4 int), (r10v10 int) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x00b6: PHI (r11v16 android.content.Context) = (r11v2 android.content.Context), (r11v17 android.content.Context) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x00b6: PHI (r12v8 boolean) = (r12v2 boolean), (r12v9 boolean) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x00b6: PHI (r13v8 boolean) = (r13v2 boolean), (r13v9 boolean) binds: [B:31:0x00b2, B:47:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:52:0x0112 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, java.lang.String] */
    public static final Object b(CollectionItemView collectionItemView, Context context, boolean z10, boolean z11, p150gi.c cVar) {
        C4155j c4155j;
        CollectionItemView collectionItemView2;
        boolean z12;
        int i10;
        boolean z13;
        Context context2;
        int i11;
        Movie movie;
        int i12;
        int i13;
        BagConfig bagConfigB;
        boolean z14;
        boolean zBooleanValue;
        String upperCase;
        Context context3;
        boolean z15;
        int iHashCode;
        C4153i c4153i;
        if (cVar instanceof C4155j) {
            c4155j = (C4155j) cVar;
            int i14 = c4155j.f51325g;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c4155j.f51325g = i14 - Integer.MIN_VALUE;
            } else {
                c4155j = new C4155j(cVar);
            }
        } else {
            c4155j = new C4155j(cVar);
        }
        Object obj = c4155j.f51324f;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i15 = c4155j.f51325g;
        if (i15 != 0) {
            if (i15 == 1) {
                i12 = c4155j.f51323e;
                z11 = c4155j.f51322d;
                z10 = c4155j.f51321c;
                context = (Context) c4155j.f51320b;
                collectionItemView2 = (CollectionItemView) c4155j.f51319a;
                p020ai.r.b(obj);
                if (i12 <= ((Number) obj).intValue()) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
            } else if (i15 == 2) {
                i12 = c4155j.f51323e;
                z11 = c4155j.f51322d;
                z10 = c4155j.f51321c;
                context = (Context) c4155j.f51320b;
                collectionItemView2 = (CollectionItemView) c4155j.f51319a;
                p020ai.r.b(obj);
                if (i12 <= ((Number) obj).intValue()) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
            } else {
                if (i15 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = c4155j.f51323e;
                z14 = c4155j.f51322d;
                z15 = c4155j.f51321c;
                context3 = (Context) c4155j.f51319a;
                p020ai.r.b(obj);
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
            Context context4 = context3;
            z13 = z15;
            context2 = context4;
            if (!zBooleanValue) {
                return Boolean.FALSE;
            }
            if (!z14) {
                return Boolean.valueOf(i10 != 0);
            }
            if (i10 == 0) {
                c4153i = f51285a;
                if (z13) {
                    kotlin.jvm.internal.l.g(context2, "context");
                    c4153i.getClass();
                    E(context2, true);
                } else {
                    c4153i.getClass();
                    E(context2, false);
                }
            }
            return Boolean.valueOf(i10 != 0);
        }
        p020ai.r.b(obj);
        if (collectionItemView == null || !(collectionItemView instanceof TvEpisode)) {
            if (collectionItemView != null && (collectionItemView instanceof Movie)) {
                movie = (Movie) collectionItemView;
                if (movie.getContentRating() == null && movie.getContentRating().getValue() != null) {
                    int iIntValue = movie.getContentRating().getValue().intValue();
                    p202ja.L0 l10 = p202ja.L0.f60507a;
                    c4155j.f51319a = collectionItemView;
                    c4155j.f51320b = context;
                    c4155j.f51321c = z10;
                    c4155j.f51322d = z11;
                    c4155j.f51323e = iIntValue;
                    c4155j.f51325g = 2;
                    Object objB = l10.b(c4155j);
                    if (objB != aVar) {
                        collectionItemView2 = collectionItemView;
                        i12 = iIntValue;
                        obj = objB;
                        if (i12 <= ((Number) obj).intValue()) {
                            i13 = 1;
                        } else {
                            i13 = 0;
                        }
                    }
                }
            }
            collectionItemView2 = collectionItemView;
            z12 = z11;
            i10 = 1;
            z13 = z10;
            context2 = context;
            i11 = 0;
            bagConfigB = C1151a.b();
            if (bagConfigB != null || z13 || i10 == 0 || collectionItemView2 == null || collectionItemView2.isDownloaded()) {
                z14 = z12;
                zBooleanValue = true;
            } else {
                String ratingWarningTitle = bagConfigB.getRatingWarningTitle();
                int ratingWarningThreshold = bagConfigB.getRatingWarningThreshold();
                kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
                ?? countryCode = bagConfigB.getCountryCode();
                f10.f62969a = countryCode;
                if (countryCode == 0) {
                    f10.f62969a = Oa.o.h(context2);
                }
                c4155j.f51319a = context2;
                c4155j.f51320b = ratingWarningTitle;
                c4155j.f51321c = z13;
                c4155j.f51322d = z12;
                c4155j.f51323e = i10;
                c4155j.f51325g = 3;
                p108ei.g gVar = new p108ei.g(com.apple.android.music.library3.W.c(c4155j));
                String str = (String) f10.f62969a;
                if (str != null) {
                    Locale locale = Locale.getDefault();
                    kotlin.jvm.internal.l.f(locale, "getDefault(...)");
                    upperCase = str.toUpperCase(locale);
                    kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
                } else {
                    upperCase = null;
                }
                if (upperCase == null || ((iHashCode = upperCase.hashCode()) == 2100 ? !upperCase.equals("AU") : !(iHashCode == 2177 ? upperCase.equals("DE") : iHashCode == 2307 ? upperCase.equals("HK") : iHashCode == 2317 && upperCase.equals("HU"))) || ratingWarningTitle.length() <= 0 || ratingWarningThreshold <= 0 || i11 < ratingWarningThreshold) {
                    gVar.resumeWith(Boolean.TRUE);
                } else if (context2 instanceof BaseActivity) {
                    C((BaseActivity) context2, gVar, ratingWarningTitle);
                } else {
                    p248lh.b.b().f(new ShowAgeGateRatingDialog(gVar, ratingWarningTitle));
                }
                Object objA = gVar.a();
                if (objA != aVar) {
                    boolean z16 = z12;
                    obj = objA;
                    z14 = z16;
                    boolean z17 = z13;
                    context3 = context2;
                    z15 = z17;
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    Context context5 = context3;
                    z13 = z15;
                    context2 = context5;
                }
            }
            if (!zBooleanValue) {
                return Boolean.FALSE;
            }
            if (!z14) {
                return Boolean.valueOf(i10 != 0);
            }
            if (i10 == 0) {
                c4153i = f51285a;
                if (z13) {
                    kotlin.jvm.internal.l.g(context2, "context");
                    c4153i.getClass();
                    E(context2, true);
                } else {
                    c4153i.getClass();
                    E(context2, false);
                }
            }
            return Boolean.valueOf(i10 != 0);
        }
        TvEpisode tvEpisode = (TvEpisode) collectionItemView;
        if (tvEpisode.getContentRating() == null || tvEpisode.getContentRating().getValue() == null) {
            if (collectionItemView != null) {
                movie = (Movie) collectionItemView;
                if (movie.getContentRating() == null) {
                }
            }
            collectionItemView2 = collectionItemView;
            z12 = z11;
            i10 = 1;
            z13 = z10;
            context2 = context;
            i11 = 0;
            bagConfigB = C1151a.b();
            if (bagConfigB != null) {
            }
            z14 = z12;
            zBooleanValue = true;
            if (!zBooleanValue) {
                return Boolean.FALSE;
            }
            if (!z14) {
                return Boolean.valueOf(i10 != 0);
            }
            if (i10 == 0) {
                c4153i = f51285a;
                if (z13) {
                    kotlin.jvm.internal.l.g(context2, "context");
                    c4153i.getClass();
                    E(context2, true);
                } else {
                    c4153i.getClass();
                    E(context2, false);
                }
            }
            return Boolean.valueOf(i10 != 0);
        }
        int iIntValue2 = tvEpisode.getContentRating().getValue().intValue();
        p202ja.L0 l11 = p202ja.L0.f60507a;
        c4155j.f51319a = collectionItemView;
        c4155j.f51320b = context;
        c4155j.f51321c = z10;
        c4155j.f51322d = z11;
        c4155j.f51323e = iIntValue2;
        c4155j.f51325g = 1;
        Object objC = l11.c(c4155j);
        if (objC != aVar) {
            collectionItemView2 = collectionItemView;
            i12 = iIntValue2;
            obj = objC;
            if (i12 <= ((Number) obj).intValue()) {
                i13 = 1;
            } else {
                i13 = 0;
            }
        }
        return aVar;
        Context context6 = context;
        i11 = i12;
        i10 = i13;
        z12 = z11;
        z13 = z10;
        context2 = context6;
        bagConfigB = C1151a.b();
        if (bagConfigB != null) {
        }
        z14 = z12;
        zBooleanValue = true;
        if (!zBooleanValue) {
            return Boolean.FALSE;
        }
        if (!z14) {
            return Boolean.valueOf(i10 != 0);
        }
        if (i10 == 0) {
            c4153i = f51285a;
            if (z13) {
                kotlin.jvm.internal.l.g(context2, "context");
                c4153i.getClass();
                E(context2, true);
            } else {
                c4153i.getClass();
                E(context2, false);
            }
        }
        return Boolean.valueOf(i10 != 0);
    }

    public static final void d(File file) {
        if (file.exists() && file.isDirectory()) {
            C5258b c5258bS = D1.c.s(file.listFiles());
            while (c5258bS.hasNext()) {
                File file2 = (File) c5258bS.next();
                if (file2.isDirectory()) {
                    d(file2);
                } else {
                    file.delete();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    public static final boolean e() {
        boolean z10;
        String strK = D1.v.e().k();
        if (strK != null) {
            boolean z11 = Gj.w.E(strK, AccountStoreInterface.StoreFrontID.STOREFRONTID_TURKEY.getStoreFrontId(), false) || Gj.w.E(strK, AccountStoreInterface.StoreFrontID.STOREFRONTID_GREECE.getStoreFrontId(), false);
            if (Locale.getDefault() == null || Locale.getDefault().getLanguage() == null) {
                z10 = false;
            } else {
                String language = Locale.getDefault().getLanguage();
                kotlin.jvm.internal.l.f(language, "getLanguage(...)");
                if (Gj.w.E(language, "en", false)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (z11 && !z10) {
                return false;
            }
        }
        return true;
    }

    public static final String f(String name) {
        Collection collectionG0;
        int length;
        kotlin.jvm.internal.l.g(name, "name");
        String strReplaceAll = f51289e.matcher(f51288d.matcher(name).replaceAll("")).replaceAll(" ");
        kotlin.jvm.internal.l.d(strReplaceAll);
        int length2 = strReplaceAll.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length2) {
            boolean z11 = kotlin.jvm.internal.l.h(strReplaceAll.charAt(!z10 ? i10 : length2), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length2--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String strReplaceAll2 = f51290f.matcher(strReplaceAll.subSequence(i10, length2 + 1).toString()).replaceAll("");
        kotlin.jvm.internal.l.d(strReplaceAll2);
        int length3 = strReplaceAll2.length() - 1;
        int i11 = 0;
        boolean z12 = false;
        while (i11 <= length3) {
            boolean z13 = kotlin.jvm.internal.l.h(strReplaceAll2.charAt(!z12 ? i11 : length3), 32) <= 0;
            if (z12) {
                if (!z13) {
                    break;
                }
                length3--;
            } else if (z13) {
                i11++;
            } else {
                z12 = true;
            }
        }
        String strReplaceAll3 = f51291g.matcher(strReplaceAll2.subSequence(i11, length3 + 1).toString()).replaceAll("$1$2");
        if (strReplaceAll3.length() > 2) {
            strReplaceAll3 = strReplaceAll3.substring(0, 2);
            kotlin.jvm.internal.l.f(strReplaceAll3, "substring(...)");
        }
        int length4 = name.length() - 1;
        int i12 = 0;
        boolean z14 = false;
        while (i12 <= length4) {
            boolean z15 = kotlin.jvm.internal.l.h(name.charAt(!z14 ? i12 : length4), 32) <= 0;
            if (z14) {
                if (!z15) {
                    break;
                }
                length4--;
            } else if (z15) {
                i12++;
            } else {
                z14 = true;
            }
        }
        String string = name.subSequence(i12, length4 + 1).toString();
        if (string.length() == 0) {
            length = 0;
        } else {
            List listH = new Gj.n("\\s+").h(0, string);
            if (!listH.isEmpty()) {
                ListIterator listIterator = listH.listIterator(listH.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        collectionG0 = p042bi.x.f36258a;
                        break;
                    }
                    if (((String) listIterator.previous()).length() != 0) {
                        collectionG0 = p042bi.v.G0(listH, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                collectionG0 = p042bi.x.f36258a;
                break;
            }
            length = collectionG0.toArray(new String[0]).length;
        }
        if (length == 1 && strReplaceAll3.length() > 1) {
            strReplaceAll3 = strReplaceAll3.substring(0, 1);
            kotlin.jvm.internal.l.f(strReplaceAll3, "substring(...)");
        }
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.l.f(locale, "getDefault(...)");
        String upperCase = strReplaceAll3.toUpperCase(locale);
        kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public static final String g() {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate localDateNow = LocalDate.now();
        kotlin.jvm.internal.l.f(localDateNow, "now(...)");
        String str = localDateNow.format(dateTimeFormatterOfPattern);
        kotlin.jvm.internal.l.f(str, "format(...)");
        return str;
    }

    public static final LocalDate h(String stringDate) {
        kotlin.jvm.internal.l.g(stringDate, "stringDate");
        LocalDate localDate = LocalDate.parse(stringDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        kotlin.jvm.internal.l.f(localDate, "parse(...)");
        return localDate;
    }

    public static final int i() {
        BagConfig bagConfigLastBagConfig = D1.v.e().d().lastBagConfig();
        Objects.toString(bagConfigLastBagConfig);
        if (bagConfigLastBagConfig == null) {
            return 0;
        }
        if (bagConfigLastBagConfig.getIsExplicitOffCountryFlag()) {
            return 1;
        }
        return bagConfigLastBagConfig.getIsExplicitAgeVerificationRequired() ? 2 : 0;
    }

    public static final String j() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.a();
        UserProfile userProfileC = Xa.c.c();
        if (userProfileC != null) {
            return userProfileC.getName();
        }
        Locale locale = Locale.getDefault();
        Objects.toString(locale);
        if (kotlin.jvm.internal.l.c(locale, Locale.SIMPLIFIED_CHINESE) || kotlin.jvm.internal.l.c(locale, Locale.TRADITIONAL_CHINESE) || kotlin.jvm.internal.l.c(locale, Locale.CHINESE)) {
            return A.c.d(D1.v.e().a().userLastName(), D1.v.e().a().userFirstName());
        }
        return kotlin.jvm.internal.l.c(locale, Locale.JAPANESE) ? C1334e.a(D1.v.e().a().userLastName(), " ", D1.v.e().a().userFirstName()) : C1334e.a(D1.v.e().a().userFirstName(), " ", D1.v.e().a().userLastName());
    }

    public static final String k(Context context, Date date) {
        kotlin.jvm.internal.l.g(context, "context");
        if (date == null) {
            return null;
        }
        double time = (new Date().getTime() - date.getTime()) / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        if (time < 0.0d) {
            time = 0.0d;
        }
        if (time < 60.0d) {
            return H4.a.b(R.string.updated_seconds_ago, context, "getString(...)");
        }
        if (time < 3600.0d) {
            int i10 = (int) (time / 60.0d);
            if (i10 < 1) {
                i10 = 1;
            }
            if (i10 == 1) {
                return H4.a.b(R.string.updated_minutes_ago_one, context, "getString(...)");
            }
            if (i10 == 2) {
                return H4.a.b(R.string.updated_minutes_ago_two, context, "getString(...)");
            }
            String quantityString = context.getResources().getQuantityString(R.plurals.updated_minutes_ago, i10, Integer.valueOf(i10));
            kotlin.jvm.internal.l.f(quantityString, "getQuantityString(...)");
            return quantityString;
        }
        if (time < 86400.0d) {
            int i11 = (int) (time / 3600.0d);
            if (i11 < 1) {
                i11 = 1;
            }
            if (i11 == 1) {
                return H4.a.b(R.string.updated_hours_ago_one, context, "getString(...)");
            }
            if (i11 == 2) {
                return H4.a.b(R.string.updated_hours_ago_two, context, "getString(...)");
            }
            String quantityString2 = context.getResources().getQuantityString(R.plurals.updated_hours_ago, i11, Integer.valueOf(i11));
            kotlin.jvm.internal.l.f(quantityString2, "getQuantityString(...)");
            return quantityString2;
        }
        if (time < 604800.0d) {
            int i12 = (int) (time / 86400.0d);
            if (i12 < 1) {
                i12 = 1;
            }
            if (i12 == 1) {
                return H4.a.b(R.string.updated_days_ago_one, context, "getString(...)");
            }
            if (i12 == 2) {
                return H4.a.b(R.string.updated_days_ago_two, context, "getString(...)");
            }
            String quantityString3 = context.getResources().getQuantityString(R.plurals.updated_days_ago, i12, Integer.valueOf(i12));
            kotlin.jvm.internal.l.f(quantityString3, "getQuantityString(...)");
            return quantityString3;
        }
        if (time >= 2626559.9670410156d) {
            return "";
        }
        int iH = p425ui.j.h((int) (time / 604800.0d), 1, 4);
        if (iH == 1) {
            return H4.a.b(R.string.updated_weeks_ago_one, context, "getString(...)");
        }
        if (iH == 2) {
            return H4.a.b(R.string.updated_weeks_ago_two, context, "getString(...)");
        }
        String quantityString4 = context.getResources().getQuantityString(R.plurals.updated_weeks_ago, iH, Integer.valueOf(iH));
        kotlin.jvm.internal.l.f(quantityString4, "getQuantityString(...)");
        return quantityString4;
    }

    public static final String l(String toEncrypt) {
        kotlin.jvm.internal.l.g(toEncrypt, "toEncrypt");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("md5");
            byte[] bytes = toEncrypt.getBytes(C1150b.f5517b);
            kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb2.append(String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1)));
            }
            String string = sb2.toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            Locale locale = Locale.getDefault();
            kotlin.jvm.internal.l.f(locale, "getDefault(...)");
            String lowerCase = string.toLowerCase(locale);
            kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
            return lowerCase;
        } catch (Exception unused) {
            return "";
        }
    }

    public static final String m(LocalDate localDate) {
        String str = localDate.format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(Locale.getDefault(), "MMMM d")).withDecimalStyle(DecimalStyle.of(Locale.getDefault())));
        kotlin.jvm.internal.l.f(str, "format(...)");
        return str;
    }

    public static final String n(int i10, TextStyle textStyle) {
        kotlin.jvm.internal.l.g(textStyle, "textStyle");
        String displayName = Month.of(i10).getDisplayName(textStyle, Locale.getDefault());
        kotlin.jvm.internal.l.f(displayName, "getDisplayName(...)");
        return displayName;
    }

    public static final String o(Context context, LocalDateTime localDateTime, boolean z10) {
        String str;
        kotlin.jvm.internal.l.g(context, "context");
        if (DateFormat.is24HourFormat(context)) {
            str = "H:mm";
        } else {
            str = (z10 && localDateTime.getMinute() == 0) ? "h a" : "h:mm a";
        }
        String str2 = localDateTime.format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(Locale.getDefault(), str), Locale.getDefault()).withDecimalStyle(DecimalStyle.of(Locale.getDefault())));
        kotlin.jvm.internal.l.f(str2, "format(...)");
        return str2;
    }

    public static final String p(int i10) {
        String str = LocalDate.of(i10, 1, 1).format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(Locale.getDefault(), "yyyy"), Locale.getDefault()).withDecimalStyle(DecimalStyle.of(Locale.getDefault())));
        kotlin.jvm.internal.l.f(str, "format(...)");
        return str;
    }

    public static final String q() {
        String explicitBadgeTreatment;
        BagConfig bagConfigB = C1151a.b();
        String str = " 🅴";
        if (bagConfigB != null && (explicitBadgeTreatment = bagConfigB.getExplicitBadgeTreatment()) != null && "korea".equalsIgnoreCase(explicitBadgeTreatment)) {
            str = " ⓳";
        }
        p202ja.L0 l10 = p202ja.L0.f60507a;
        p202ja.L0.a().h(p202ja.L0.f60514h, str);
        return str;
    }

    public static final boolean r(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        return !(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f);
    }

    public static final EnumC4182x s() {
        EnumC4182x enumC4182x;
        p202ja.a1.f60659a.getClass();
        boolean zBooleanValue = ((Boolean) p202ja.a1.j().d(p202ja.a1.f60668j, Boolean.FALSE)).booleanValue();
        C4153i c4153i = f51285a;
        if (!zBooleanValue || A.b.g()) {
            String strC = c4153i.c();
            if (strC == null) {
                enumC4182x = EnumC4182x.NOT_CIP_ELIGIBLE;
            } else {
                enumC4182x = strC.equals("cip_code_engagementCheckInProgress") ? EnumC4182x.CIP_CHECK_IN_PROGRESS : EnumC4182x.CIP_ELIGIBLE;
            }
        } else {
            enumC4182x = EnumC4182x.HAS_CIP_LINKED_INDICATOR;
        }
        c4153i.c();
        Objects.toString(enumC4182x);
        return enumC4182x;
    }

    public static final boolean t() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.a();
        return Xa.c.e();
    }

    public static final boolean u() {
        BagConfig bagConfigB = C1151a.b();
        Uri redeemOfferUrl = bagConfigB != null ? bagConfigB.getRedeemOfferUrl() : null;
        boolean z10 = String.valueOf(redeemOfferUrl).length() > 0;
        Objects.toString(redeemOfferUrl);
        return z10;
    }

    public static final boolean v(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        boolean zW = w(context);
        w(context);
        BagConfig bagConfigB = C1151a.b();
        boolean zIsPanamaEnabledServerSide = bagConfigB != null ? bagConfigB.isPanamaEnabledServerSide() : false;
        if (zW) {
            return zIsPanamaEnabledServerSide;
        }
        return false;
    }

    public static final boolean w(Context context) {
        C5158e c5158e = C5158e.f61153d;
        kotlin.jvm.internal.l.f(c5158e, "getInstance(...)");
        kotlin.jvm.internal.l.d(context);
        return c5158e.b(context, C5159f.f61154a) == 0;
    }

    public static final boolean x(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static final boolean y(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        C5105b c5105b = C5105b.f60694a;
        c5105b.getClass();
        ((Number) C5105b.a().d(C5105b.f60699f, 0)).intValue();
        c5105b.getClass();
        Object objD = C5105b.a().d(C5105b.f60695b, -1);
        if (((Number) objD).intValue() < 0) {
            objD = null;
        }
        Integer num = (Integer) objD;
        c5105b.getClass();
        Object objD2 = C5105b.a().d(C5105b.f60696c, -1);
        Integer num2 = (Integer) (((Number) objD2).intValue() >= 0 ? objD2 : null);
        kotlin.jvm.internal.l.g(f51285a, "<this>");
        if (num2 != null && num2.intValue() < 13) {
            return true;
        }
        if (num == null || num.intValue() < 13) {
            return p202ja.a1.f();
        }
        return false;
    }

    public static final boolean z() {
        long ageVerificationExpirationDate = MediaPlaybackPreferences.getInstance().getAgeVerificationExpirationDate();
        if (ageVerificationExpirationDate <= 0 || System.currentTimeMillis() >= ageVerificationExpirationDate) {
            return false;
        }
        System.currentTimeMillis();
        return true;
    }

    public final String c() {
        a<String> aVar = f51292h;
        if (aVar != null) {
            return aVar.f51294a;
        }
        synchronized (this) {
            a<String> aVar2 = f51292h;
            if (aVar2 != null) {
                return aVar2.f51294a;
            }
            p202ja.a1.f60659a.getClass();
            String str = (String) p202ja.a1.j().d(p202ja.a1.f60667i, "");
            if (str.length() == 0) {
                str = null;
            }
            f51292h = new a<>(str);
            return str;
        }
    }
}
