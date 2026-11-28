package p830q9;

import ai.C8541r;
import bi.C10075n;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.ErrorMeta;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.utils.C15515P0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.IOException;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p1000zh.AbstractC25927m;
import p259M6.C3651d;
import p850r9.C22931a;
import p850r9.C22932b;
import p850r9.C22934d;
import p850r9.C22935e;
import p850r9.C22936f;
import p850r9.C22937g;
import p850r9.C22938h;
import p850r9.C22939i;
import p850r9.C22940j;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;
import p947x6.C24914a;
import p947x6.EnumC24915b;

/* JADX INFO: renamed from: q9.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22774l {

    /* JADX INFO: renamed from: a */
    public final String f75865a = C22774l.class.getSimpleName();

    /* JADX WARN: Code duplicated, block: B:70:0x00d8  */
    /* JADX INFO: renamed from: f */
    public static C22932b m29103f(MediaApiResponse mediaApiResponse) {
        String str;
        Error error;
        ErrorMeta meta;
        Error error2;
        Error error3;
        Error error4;
        Error error5;
        Error error6;
        Error error7;
        ErrorMeta meta2;
        Error error8;
        Error error9;
        Error error10;
        Error[] errors = mediaApiResponse.getErrors();
        if (errors != null && (error10 = (Error) C10075n.m14363W(0, errors)) != null) {
            error10.getStatus();
        }
        Error[] errors2 = mediaApiResponse.getErrors();
        if (errors2 != null && (error9 = (Error) C10075n.m14363W(0, errors2)) != null) {
            error9.getCode();
        }
        Error[] errors3 = mediaApiResponse.getErrors();
        if (errors3 != null && (error8 = (Error) C10075n.m14363W(0, errors3)) != null) {
            error8.getTitle();
        }
        Error[] errors4 = mediaApiResponse.getErrors();
        if (errors4 != null && (error7 = (Error) C10075n.m14363W(0, errors4)) != null && (meta2 = error7.getMeta()) != null) {
            meta2.getReason();
        }
        Error[] errors5 = mediaApiResponse.getErrors();
        Integer status = (errors5 == null || (error6 = (Error) C10075n.m14363W(0, errors5)) == null) ? null : error6.getStatus();
        if (status != null && status.intValue() == 400) {
            Error[] errors6 = mediaApiResponse.getErrors();
            if (C19981l.m26521c((errors6 == null || (error5 = (Error) C10075n.m14363W(0, errors6)) == null) ? null : error5.getCode(), "40017")) {
                str = "CAN_JOIN_COLLABORATION_INVITE_EXPIRED";
            } else {
                str = "CAN_JOIN_COLLABORATION_ERROR";
            }
        } else if (status != null && status.intValue() == 409) {
            Error[] errors7 = mediaApiResponse.getErrors();
            String reason = (errors7 == null || (error = (Error) C10075n.m14363W(0, errors7)) == null || (meta = error.getMeta()) == null) ? null : meta.getReason();
            if (reason != null && reason.length() != 0 && reason.equals("max-collaborators-reached")) {
                str = "COLLABORATION_MAX_ACTIVE_COLLABORATORS";
            } else if (reason == null || reason.length() == 0 || !reason.equals("max-pending-collaborators-reached")) {
                str = "CAN_JOIN_COLLABORATION_ERROR";
            } else {
                str = "COLLABORATION_MAX_PENDING_REQUEST";
            }
        } else {
            str = "CAN_JOIN_COLLABORATION_ERROR";
        }
        String str2 = str;
        Error[] errors8 = mediaApiResponse.getErrors();
        Integer status2 = (errors8 == null || (error4 = (Error) C10075n.m14363W(0, errors8)) == null) ? null : error4.getStatus();
        Error[] errors9 = mediaApiResponse.getErrors();
        String title = (errors9 == null || (error3 = (Error) C10075n.m14363W(0, errors9)) == null) ? null : error3.getTitle();
        Error[] errors10 = mediaApiResponse.getErrors();
        return new C22932b(new Error((String) null, status2, str2, title, (errors10 == null || (error2 = (Error) C10075n.m14363W(0, errors10)) == null) ? null : error2.getDetail(), (ErrorMeta) null, 33, (C19976g) null), null, null, 6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: a */
    public final Object m29104a(long j10, Pair[] pairArr, AbstractC18775c abstractC18775c) {
        C22764b c22764b;
        String str;
        if (abstractC18775c instanceof C22764b) {
            c22764b = (C22764b) abstractC18775c;
            int i10 = c22764b.f75822d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c22764b.f75822d = i10 - Integer.MIN_VALUE;
            } else {
                c22764b = new C22764b(this, abstractC18775c);
            }
        } else {
            c22764b = new C22764b(this, abstractC18775c);
        }
        Object objM19376a = c22764b.f75820b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c22764b.f75822d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM19376a);
                C19981l.m26524f(Arrays.toString(pairArr), "toString(...)");
                if (pairArr.length == 0) {
                    throw new IllegalArgumentException("No profile to approve or deny");
                }
                C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, j10);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    throw new IllegalStateException(this.f75865a.concat(" : approveCollaboration: MediaLibrary is null").toString());
                }
                AbstractC25927m<C24914a> abstractC25927mM15116U = ((C10503a) mediaLibraryM15114d0).m15116U(c3651d, pairArr);
                c22764b.f75819a = this;
                c22764b.f75822d = 1;
                objM19376a = C15515P0.m19376a(abstractC25927mM15116U, c22764b);
                if (objM19376a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c22764b.f75819a;
                C8541r.m11034b(objM19376a);
            }
            C19981l.m26524f(objM19376a, "toSuspendable(...)");
            C24914a c24914a = (C24914a) objM19376a;
            SVMediaError sVMediaError = c24914a.f84854a;
            if (sVMediaError.code() != null && sVMediaError.code() != SVMediaError.EnumC10513a.NoError) {
                String str2 = this.f75865a;
                SVMediaError.EnumC10513a enumC10513aCode = sVMediaError.code();
                sVMediaError.code().getClass();
                Objects.toString(enumC10513aCode);
                int i12 = c24914a.f84859f;
                if (i12 == 0) {
                    return new C22931a(new Error((String) null, new Integer(sVMediaError.code().m15147a()), "APPROVE_COLLABORATION_ERROR", (String) null, sVMediaError.code().name(), (ErrorMeta) null, 41, (C19976g) null));
                }
                if (i12 != 1) {
                    str = i12 != 2 ? "UNKNOWN_ERROR" : "COLLABORATION_MAX_PENDING_REQUEST";
                } else {
                    str = "COLLABORATION_MAX_ACTIVE_COLLABORATORS";
                }
                return new C22931a(new Error((String) null, (Integer) 0, str, (String) null, "", (ErrorMeta) null, 41, (C19976g) null));
            }
            return new C22931a(null);
        } catch (Exception e10) {
            return new C22931a(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, e10.getMessage(), (ErrorMeta) null, 43, (C19976g) null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: b */
    public final Object m29105b(String str, String str2, AbstractC18775c abstractC18775c) {
        C22765c c22765c;
        MediaEntity mediaEntity;
        Attributes attributes;
        MediaEntity mediaEntity2;
        Attributes attributes2;
        C22774l c22774l = this;
        if (abstractC18775c instanceof C22765c) {
            c22765c = (C22765c) abstractC18775c;
            int i10 = c22765c.f75826d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c22765c.f75826d = i10 - Integer.MIN_VALUE;
            } else {
                c22765c = new C22765c(c22774l, abstractC18775c);
            }
        } else {
            c22765c = new C22765c(c22774l, abstractC18775c);
        }
        Object objM30632r0 = c22765c.f75824b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c22765c.f75826d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM30632r0);
                if (str.length() == 0) {
                    throw new IllegalArgumentException("playlist global id is empty");
                }
                InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
                c22765c.f75823a = c22774l;
                c22765c.f75826d = 1;
                objM30632r0 = ((C24445Q) interfaceC24474aM1576h).m30632r0(str, str2, c22765c);
                if (objM30632r0 == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c22774l = c22765c.f75823a;
                C8541r.m11034b(objM30632r0);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objM30632r0;
            if (mediaApiResponse == null) {
                throw new IOException();
            }
            if (mediaApiResponse.getErrors() != null) {
                Error[] errors = mediaApiResponse.getErrors();
                C19981l.m26522d(errors);
                if (errors.length != 0) {
                    c22774l.getClass();
                    return m29103f(mediaApiResponse);
                }
            }
            String str3 = c22774l.f75865a;
            MediaEntity[] data = mediaApiResponse.getData();
            String joinedStatus = (data == null || (mediaEntity2 = data[0]) == null || (attributes2 = mediaEntity2.getAttributes()) == null) ? null : attributes2.getJoinedStatus();
            MediaEntity[] data2 = mediaApiResponse.getData();
            Boolean openInvitation = (data2 == null || (mediaEntity = data2[0]) == null || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getOpenInvitation();
            for (EnumC24915b enumC24915b : EnumC24915b.values()) {
                if (C19981l.m26521c(enumC24915b.m31104a(), joinedStatus)) {
                    return new C22932b(null, openInvitation, enumC24915b, 1);
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (Exception e10) {
            String str4 = c22774l.f75865a;
            e10.getMessage();
            return new C22932b(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, e10.getMessage(), (ErrorMeta) null, 43, (C19976g) null), null, null, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: c */
    public final Object m29106c(long j10, boolean z10, AbstractC18775c abstractC18775c) {
        C22766d c22766d;
        String str;
        if (abstractC18775c instanceof C22766d) {
            c22766d = (C22766d) abstractC18775c;
            int i10 = c22766d.f75830d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c22766d.f75830d = i10 - Integer.MIN_VALUE;
            } else {
                c22766d = new C22766d(this, abstractC18775c);
            }
        } else {
            c22766d = new C22766d(this, abstractC18775c);
        }
        Object objM19376a = c22766d.f75828b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c22766d.f75830d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM19376a);
                C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, j10);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    throw new IllegalStateException(this.f75865a.concat(" : changeCollaborationInviteType: MediaLibrary is null").toString());
                }
                AbstractC25927m<C24914a> abstractC25927mM15117V = ((C10503a) mediaLibraryM15114d0).m15117V(c3651d, z10);
                c22766d.f75827a = this;
                c22766d.f75830d = 1;
                objM19376a = C15515P0.m19376a(abstractC25927mM15117V, c22766d);
                if (objM19376a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c22766d.f75827a;
                C8541r.m11034b(objM19376a);
            }
            C19981l.m26524f(objM19376a, "toSuspendable(...)");
            C24914a c24914a = (C24914a) objM19376a;
            SVMediaError sVMediaError = c24914a.f84854a;
            if (sVMediaError.code() != null && sVMediaError.code() != SVMediaError.EnumC10513a.NoError) {
                String str2 = this.f75865a;
                SVMediaError.EnumC10513a enumC10513aCode = sVMediaError.code();
                sVMediaError.code().getClass();
                Objects.toString(enumC10513aCode);
                int i12 = c24914a.f84859f;
                if (i12 == 0) {
                    return new C22935e(new Error((String) null, new Integer(sVMediaError.code().m15147a()), "CHANGE_INVITE_COLLABORATION_ERROR", (String) null, sVMediaError.code().name(), (ErrorMeta) null, 41, (C19976g) null));
                }
                if (i12 != 1) {
                    str = i12 != 2 ? "UNKNOWN_ERROR" : "COLLABORATION_MAX_PENDING_REQUEST";
                } else {
                    str = "COLLABORATION_MAX_ACTIVE_COLLABORATORS";
                }
                return new C22935e(new Error((String) null, (Integer) 0, str, (String) null, "", (ErrorMeta) null, 41, (C19976g) null));
            }
            return new C22935e(null);
        } catch (Exception e10) {
            String str3 = this.f75865a;
            e10.getMessage();
            return new C22935e(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, e10.getMessage(), (ErrorMeta) null, 43, (C19976g) null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:53:0x0221  */
    /* JADX WARN: Code duplicated, block: B:55:0x022f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0232  */
    /* JADX WARN: Code duplicated, block: B:58:0x0235  */
    /* JADX WARN: Code duplicated, block: B:59:0x023a  */
    /* JADX WARN: Code duplicated, block: B:62:0x023e  */
    /* JADX WARN: Code duplicated, block: B:66:0x024d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0250  */
    /* JADX WARN: Code duplicated, block: B:69:0x0253  */
    /* JADX WARN: Code duplicated, block: B:78:0x0272  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:83:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:90:0x0284 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [androidx.lifecycle.K, com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:30:0x010f
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: d */
    public final java.lang.Object m29107d(long r29, gi.AbstractC18775c r31) {
        /*
            Method dump skipped, instruction units count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p830q9.C22774l.m29107d(long, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: e */
    public final Object m29108e(long j10, AbstractC18775c abstractC18775c) {
        C22768f c22768f;
        C22774l c22774l = this;
        if (abstractC18775c instanceof C22768f) {
            c22768f = (C22768f) abstractC18775c;
            int i10 = c22768f.f75844d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c22768f.f75844d = i10 - Integer.MIN_VALUE;
            } else {
                c22768f = new C22768f(c22774l, abstractC18775c);
            }
        } else {
            c22768f = new C22768f(c22774l, abstractC18775c);
        }
        Object objM19376a = c22768f.f75842b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c22768f.f75844d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM19376a);
                C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, j10);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    throw new IllegalStateException(c22774l.f75865a.concat(" : endCollaboration: MediaLibrary is null").toString());
                }
                AbstractC25927m<C24914a> abstractC25927mM15121b0 = ((C10503a) mediaLibraryM15114d0).m15121b0(c3651d);
                c22768f.f75841a = c22774l;
                c22768f.f75844d = 1;
                objM19376a = C15515P0.m19376a(abstractC25927mM15121b0, c22768f);
                if (objM19376a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c22774l = c22768f.f75841a;
                C8541r.m11034b(objM19376a);
            }
            C19981l.m26524f(objM19376a, "toSuspendable(...)");
            C24914a c24914a = (C24914a) objM19376a;
            SVMediaError sVMediaError = c24914a.f84854a;
            if (sVMediaError.code() != null && sVMediaError.code() != SVMediaError.EnumC10513a.NoError) {
                String str = c22774l.f75865a;
                SVMediaError.EnumC10513a enumC10513aCode = sVMediaError.code();
                sVMediaError.code().getClass();
                Objects.toString(enumC10513aCode);
                int iM15147a = sVMediaError.code().m15147a();
                return new C22934d(new Error((String) null, new Integer(iM15147a), "END_COLLABORATION_ERROR", (String) null, sVMediaError.code().name(), (ErrorMeta) null, 41, (C19976g) null), null, 2);
            }
            return new C22934d(null, new Long(c24914a.f84857d), 1);
        } catch (Exception e10) {
            return new C22934d(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, e10.getMessage(), (ErrorMeta) null, 43, (C19976g) null), null, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: g */
    public final Object m29109g(String str, String str2, AbstractC18775c abstractC18775c) {
        C22769g c22769g;
        String str3;
        C22774l c22774l = this;
        if (abstractC18775c instanceof C22769g) {
            c22769g = (C22769g) abstractC18775c;
            int i10 = c22769g.f75848d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c22769g.f75848d = i10 - Integer.MIN_VALUE;
            } else {
                c22769g = new C22769g(c22774l, abstractC18775c);
            }
        } else {
            c22769g = new C22769g(c22774l, abstractC18775c);
        }
        Object objM19376a = c22769g.f75846b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c22769g.f75848d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM19376a);
                if (str.length() == 0) {
                    throw new IllegalArgumentException("playlist global id is empty");
                }
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    throw new IllegalStateException(c22774l.f75865a.concat(" : joinCollaboration: MediaLibrary is null").toString());
                }
                AbstractC25927m<C24914a> abstractC25927mM15125g0 = ((C10503a) mediaLibraryM15114d0).m15125g0(str, str2);
                c22769g.f75845a = c22774l;
                c22769g.f75848d = 1;
                objM19376a = C15515P0.m19376a(abstractC25927mM15125g0, c22769g);
                if (objM19376a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c22774l = c22769g.f75845a;
                C8541r.m11034b(objM19376a);
            }
            C19981l.m26524f(objM19376a, "toSuspendable(...)");
            C24914a c24914a = (C24914a) objM19376a;
            SVMediaError sVMediaError = c24914a.f84854a;
            if (sVMediaError.code() != null && sVMediaError.code() != SVMediaError.EnumC10513a.NoError) {
                String str4 = c22774l.f75865a;
                SVMediaError.EnumC10513a enumC10513aCode = sVMediaError.code();
                sVMediaError.code().getClass();
                Objects.toString(enumC10513aCode);
                int i12 = c24914a.f84859f;
                if (i12 == 0) {
                    return new C22936f(new Error((String) null, new Integer(sVMediaError.code().m15147a()), "JOIN_COLLABORATION_ERROR_CLOSED_INVITE_LINK", (String) null, sVMediaError.code().name(), (ErrorMeta) null, 41, (C19976g) null), null, null, 6);
                }
                if (i12 != 1) {
                    str3 = i12 != 2 ? "UNKNOWN_ERROR" : "COLLABORATION_MAX_PENDING_REQUEST";
                } else {
                    str3 = "COLLABORATION_MAX_ACTIVE_COLLABORATORS";
                }
                return new C22936f(new Error((String) null, (Integer) 0, str3, (String) null, "", (ErrorMeta) null, 41, (C19976g) null), null, null, 6);
            }
            return new C22936f(null, c24914a.f84858e, new Long(c24914a.f84857d), 1);
        } catch (Exception e10) {
            String str5 = c22774l.f75865a;
            e10.getMessage();
            return new C22936f(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, e10.getMessage(), (ErrorMeta) null, 43, (C19976g) null), null, null, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: h */
    public final Object m29110h(long j10, AbstractC18775c abstractC18775c) {
        C22770h c22770h;
        if (abstractC18775c instanceof C22770h) {
            c22770h = (C22770h) abstractC18775c;
            int i10 = c22770h.f75852d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c22770h.f75852d = i10 - Integer.MIN_VALUE;
            } else {
                c22770h = new C22770h(this, abstractC18775c);
            }
        } else {
            c22770h = new C22770h(this, abstractC18775c);
        }
        Object objM19376a = c22770h.f75850b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c22770h.f75852d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM19376a);
                C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, j10);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    throw new IllegalStateException(this.f75865a.concat(" : leaveCollaboration: MediaLibrary is null").toString());
                }
                AbstractC25927m<C24914a> abstractC25927mM15127i0 = ((C10503a) mediaLibraryM15114d0).m15127i0(c3651d);
                c22770h.f75849a = this;
                c22770h.f75852d = 1;
                objM19376a = C15515P0.m19376a(abstractC25927mM15127i0, c22770h);
                if (objM19376a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c22770h.f75849a;
                C8541r.m11034b(objM19376a);
            }
            C19981l.m26524f(objM19376a, "toSuspendable(...)");
            SVMediaError sVMediaError = ((C24914a) objM19376a).f84854a;
            if (sVMediaError.code() != null && sVMediaError.code() != SVMediaError.EnumC10513a.NoError) {
                String str = this.f75865a;
                SVMediaError.EnumC10513a enumC10513aCode = sVMediaError.code();
                sVMediaError.code().getClass();
                Objects.toString(enumC10513aCode);
                int iM15147a = sVMediaError.code().m15147a();
                return new C22937g(new Error((String) null, new Integer(iM15147a), "LEAVE_COLLABORATION_ERROR", (String) null, sVMediaError.code().name(), (ErrorMeta) null, 41, (C19976g) null));
            }
            return new C22937g(null);
        } catch (Exception e10) {
            return new C22937g(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, e10.getMessage(), (ErrorMeta) null, 43, (C19976g) null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: i */
    public final Object m29111i(long j10, AbstractC18775c abstractC18775c, String str) {
        C22771i c22771i;
        if (abstractC18775c instanceof C22771i) {
            c22771i = (C22771i) abstractC18775c;
            int i10 = c22771i.f75856d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c22771i.f75856d = i10 - Integer.MIN_VALUE;
            } else {
                c22771i = new C22771i(this, abstractC18775c);
            }
        } else {
            c22771i = new C22771i(this, abstractC18775c);
        }
        Object objM19376a = c22771i.f75854b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c22771i.f75856d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM19376a);
                if (str.length() == 0) {
                    throw new IllegalArgumentException("social profile id is empty");
                }
                C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, j10);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    throw new IllegalStateException(this.f75865a.concat(" : removeCollaboration: MediaLibrary is null").toString());
                }
                AbstractC25927m<C24914a> abstractC25927mM15132n0 = ((C10503a) mediaLibraryM15114d0).m15132n0(c3651d, str);
                c22771i.f75853a = this;
                c22771i.f75856d = 1;
                objM19376a = C15515P0.m19376a(abstractC25927mM15132n0, c22771i);
                if (objM19376a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c22771i.f75853a;
                C8541r.m11034b(objM19376a);
            }
            C19981l.m26524f(objM19376a, "toSuspendable(...)");
            SVMediaError sVMediaError = ((C24914a) objM19376a).f84854a;
            if (sVMediaError.code() != null && sVMediaError.code() != SVMediaError.EnumC10513a.NoError) {
                String str2 = this.f75865a;
                SVMediaError.EnumC10513a enumC10513aCode = sVMediaError.code();
                sVMediaError.code().getClass();
                Objects.toString(enumC10513aCode);
                int iM15147a = sVMediaError.code().m15147a();
                return new C22938h(new Error((String) null, new Integer(iM15147a), "REMOVE_COLLABORATION_ERROR", (String) null, sVMediaError.code().name(), (ErrorMeta) null, 41, (C19976g) null));
            }
            return new C22938h(null);
        } catch (Exception e10) {
            return new C22938h(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, e10.getMessage(), (ErrorMeta) null, 43, (C19976g) null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: j */
    public final Object m29112j(long j10, AbstractC18775c abstractC18775c) {
        C22772j c22772j;
        C22774l c22774l = this;
        if (abstractC18775c instanceof C22772j) {
            c22772j = (C22772j) abstractC18775c;
            int i10 = c22772j.f75860d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c22772j.f75860d = i10 - Integer.MIN_VALUE;
            } else {
                c22772j = new C22772j(c22774l, abstractC18775c);
            }
        } else {
            c22772j = new C22772j(c22774l, abstractC18775c);
        }
        Object objM19376a = c22772j.f75858b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c22772j.f75860d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM19376a);
                C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, j10);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    throw new IllegalStateException(c22774l.f75865a.concat(" : resetPlaylistCollaborationInviteUrl: MediaLibrary is null").toString());
                }
                AbstractC25927m<C24914a> abstractC25927mM15134p0 = ((C10503a) mediaLibraryM15114d0).m15134p0(c3651d);
                c22772j.f75857a = c22774l;
                c22772j.f75860d = 1;
                objM19376a = C15515P0.m19376a(abstractC25927mM15134p0, c22772j);
                if (objM19376a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c22774l = c22772j.f75857a;
                C8541r.m11034b(objM19376a);
            }
            C19981l.m26524f(objM19376a, "toSuspendable(...)");
            C24914a c24914a = (C24914a) objM19376a;
            SVMediaError sVMediaError = c24914a.f84854a;
            if (sVMediaError.code() != null && sVMediaError.code() != SVMediaError.EnumC10513a.NoError) {
                String str = c22774l.f75865a;
                SVMediaError.EnumC10513a enumC10513aCode = sVMediaError.code();
                sVMediaError.code().getClass();
                Objects.toString(enumC10513aCode);
                int iM15147a = sVMediaError.code().m15147a();
                return new C22939i(new Error((String) null, new Integer(iM15147a), "RESET_INVITE_LINK_COLLABORATION_ERROR", (String) null, sVMediaError.code().name(), (ErrorMeta) null, 41, (C19976g) null), null, null, 6);
            }
            return new C22939i(null, c24914a.f84855b, new Long(c24914a.f84856c), 1);
        } catch (Exception e10) {
            return new C22939i(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, e10.getMessage(), (ErrorMeta) null, 43, (C19976g) null), null, null, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: k */
    public final Object m29113k(long j10, boolean z10, AbstractC18775c abstractC18775c) {
        C22773k c22773k;
        if (abstractC18775c instanceof C22773k) {
            c22773k = (C22773k) abstractC18775c;
            int i10 = c22773k.f75864d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c22773k.f75864d = i10 - Integer.MIN_VALUE;
            } else {
                c22773k = new C22773k(this, abstractC18775c);
            }
        } else {
            c22773k = new C22773k(this, abstractC18775c);
        }
        Object objM19376a = c22773k.f75862b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c22773k.f75864d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM19376a);
                C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, j10);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    throw new IllegalStateException(this.f75865a.concat(" : startCollaboration: MediaLibrary is null").toString());
                }
                AbstractC25927m<C24914a> abstractC25927mM15138t0 = ((C10503a) mediaLibraryM15114d0).m15138t0(c3651d, z10);
                c22773k.f75861a = this;
                c22773k.f75864d = 1;
                objM19376a = C15515P0.m19376a(abstractC25927mM15138t0, c22773k);
                if (objM19376a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c22773k.f75861a;
                C8541r.m11034b(objM19376a);
            }
            C19981l.m26524f(objM19376a, "toSuspendable(...)");
            C24914a c24914a = (C24914a) objM19376a;
            SVMediaError sVMediaError = c24914a.f84854a;
            if (sVMediaError.code() != null && sVMediaError.code() != SVMediaError.EnumC10513a.NoError) {
                String str = this.f75865a;
                SVMediaError.EnumC10513a enumC10513aCode = sVMediaError.code();
                sVMediaError.code().getClass();
                Objects.toString(enumC10513aCode);
                int iM15147a = sVMediaError.code().m15147a();
                return new C22940j(new Error((String) null, new Integer(iM15147a), "START_COLLABORATION_ERROR", (String) null, sVMediaError.code().name(), (ErrorMeta) null, 41, (C19976g) null), null, null, null, 30);
            }
            return new C22940j(null, c24914a.f84855b, new Long(c24914a.f84856c), new Long(c24914a.f84857d), 1);
        } catch (Throwable th2) {
            String str2 = this.f75865a;
            th2.getMessage();
            return new C22940j(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, th2.getMessage(), (ErrorMeta) null, 43, (C19976g) null), null, null, null, 30);
        }
    }
}
