package p339q9;

import M6.d;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.ErrorMeta;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.utils.P0;
import java.io.IOException;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.C5263g;
import p020ai.r;
import p042bi.n;
import p129fi.a;
import p150gi.c;
import p359r9.b;
import p359r9.e;
import p359r9.f;
import p359r9.g;
import p359r9.h;
import p359r9.i;
import p359r9.j;
import p455w9.InterfaceC6589a;
import p455w9.Q;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74157a = l.class.getSimpleName();

    /* JADX WARN: Code duplicated, block: B:70:0x00d8  */
    public static b f(MediaApiResponse mediaApiResponse) {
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
        if (errors != null && (error10 = (Error) n.W(0, errors)) != null) {
            error10.getStatus();
        }
        Error[] errors2 = mediaApiResponse.getErrors();
        if (errors2 != null && (error9 = (Error) n.W(0, errors2)) != null) {
            error9.getCode();
        }
        Error[] errors3 = mediaApiResponse.getErrors();
        if (errors3 != null && (error8 = (Error) n.W(0, errors3)) != null) {
            error8.getTitle();
        }
        Error[] errors4 = mediaApiResponse.getErrors();
        if (errors4 != null && (error7 = (Error) n.W(0, errors4)) != null && (meta2 = error7.getMeta()) != null) {
            meta2.getReason();
        }
        Error[] errors5 = mediaApiResponse.getErrors();
        Integer status = (errors5 == null || (error6 = (Error) n.W(0, errors5)) == null) ? null : error6.getStatus();
        if (status != null && status.intValue() == 400) {
            Error[] errors6 = mediaApiResponse.getErrors();
            if (kotlin.jvm.internal.l.c((errors6 == null || (error5 = (Error) n.W(0, errors6)) == null) ? null : error5.getCode(), "40017")) {
                str = "CAN_JOIN_COLLABORATION_INVITE_EXPIRED";
            } else {
                str = "CAN_JOIN_COLLABORATION_ERROR";
            }
        } else if (status != null && status.intValue() == 409) {
            Error[] errors7 = mediaApiResponse.getErrors();
            String reason = (errors7 == null || (error = (Error) n.W(0, errors7)) == null || (meta = error.getMeta()) == null) ? null : meta.getReason();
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
        Integer status2 = (errors8 == null || (error4 = (Error) n.W(0, errors8)) == null) ? null : error4.getStatus();
        Error[] errors9 = mediaApiResponse.getErrors();
        String title = (errors9 == null || (error3 = (Error) n.W(0, errors9)) == null) ? null : error3.getTitle();
        Error[] errors10 = mediaApiResponse.getErrors();
        return new b(new Error((String) null, status2, str2, title, (errors10 == null || (error2 = (Error) n.W(0, errors10)) == null) ? null : error2.getDetail(), (ErrorMeta) null, 33, (C5263g) null), null, null, 6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(long j10, Pair[] pairArr, c cVar) {
        b bVar;
        String str;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f74114d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f74114d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object objA = bVar.f74112b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = bVar.f74114d;
        try {
            if (i11 == 0) {
                r.b(objA);
                kotlin.jvm.internal.l.f(Arrays.toString(pairArr), "toString(...)");
                if (pairArr.length == 0) {
                    throw new IllegalArgumentException("No profile to approve or deny");
                }
                d dVar = new d(MediaLibrary.e.EntityTypeContainer, d.b.ID_TYPE_PID, j10);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    throw new IllegalStateException(this.f74157a.concat(" : approveCollaboration: MediaLibrary is null").toString());
                }
                m<p472x6.a> mVarU = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).U(dVar, pairArr);
                bVar.f74111a = this;
                bVar.f74114d = 1;
                objA = P0.a(mVarU, bVar);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = bVar.f74111a;
                r.b(objA);
            }
            kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
            p472x6.a aVar2 = (p472x6.a) objA;
            SVMediaError sVMediaError = aVar2.f83000a;
            if (sVMediaError.code() != null && sVMediaError.code() != SVMediaError.a.NoError) {
                String str2 = this.f74157a;
                SVMediaError.a aVarCode = sVMediaError.code();
                sVMediaError.code().getClass();
                Objects.toString(aVarCode);
                int i12 = aVar2.f83005f;
                if (i12 == 0) {
                    return new p359r9.a(new Error((String) null, new Integer(sVMediaError.code().a()), "APPROVE_COLLABORATION_ERROR", (String) null, sVMediaError.code().name(), (ErrorMeta) null, 41, (C5263g) null));
                }
                if (i12 != 1) {
                    str = i12 != 2 ? "UNKNOWN_ERROR" : "COLLABORATION_MAX_PENDING_REQUEST";
                } else {
                    str = "COLLABORATION_MAX_ACTIVE_COLLABORATORS";
                }
                return new p359r9.a(new Error((String) null, (Integer) 0, str, (String) null, "", (ErrorMeta) null, 41, (C5263g) null));
            }
            return new p359r9.a(null);
        } catch (Exception e10) {
            return new p359r9.a(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, e10.getMessage(), (ErrorMeta) null, 43, (C5263g) null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(String str, String str2, c cVar) {
        c cVar2;
        MediaEntity mediaEntity;
        Attributes attributes;
        MediaEntity mediaEntity2;
        Attributes attributes2;
        l lVar = this;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f74118d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f74118d = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(lVar, cVar);
            }
        } else {
            cVar2 = new c(lVar, cVar);
        }
        Object objR0 = cVar2.f74116b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f74118d;
        try {
            if (i11 == 0) {
                r.b(objR0);
                if (str.length() == 0) {
                    throw new IllegalArgumentException("playlist global id is empty");
                }
                InterfaceC6589a interfaceC6589aH = E.a.h();
                cVar2.f74115a = lVar;
                cVar2.f74118d = 1;
                objR0 = ((Q) interfaceC6589aH).r0(str, str2, cVar2);
                if (objR0 == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lVar = cVar2.f74115a;
                r.b(objR0);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objR0;
            if (mediaApiResponse == null) {
                throw new IOException();
            }
            if (mediaApiResponse.getErrors() != null) {
                Error[] errors = mediaApiResponse.getErrors();
                kotlin.jvm.internal.l.d(errors);
                if (errors.length != 0) {
                    lVar.getClass();
                    return f(mediaApiResponse);
                }
            }
            String str3 = lVar.f74157a;
            MediaEntity[] data = mediaApiResponse.getData();
            String joinedStatus = (data == null || (mediaEntity2 = data[0]) == null || (attributes2 = mediaEntity2.getAttributes()) == null) ? null : attributes2.getJoinedStatus();
            MediaEntity[] data2 = mediaApiResponse.getData();
            Boolean openInvitation = (data2 == null || (mediaEntity = data2[0]) == null || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getOpenInvitation();
            for (p472x6.b bVar : p472x6.b.values()) {
                if (kotlin.jvm.internal.l.c(bVar.a(), joinedStatus)) {
                    return new b(null, openInvitation, bVar, 1);
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (Exception e10) {
            String str4 = lVar.f74157a;
            e10.getMessage();
            return new b(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, e10.getMessage(), (ErrorMeta) null, 43, (C5263g) null), null, null, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object c(long j10, boolean z10, c cVar) {
        d dVar;
        String str;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f74122d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f74122d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object objA = dVar.f74120b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = dVar.f74122d;
        try {
            if (i11 == 0) {
                r.b(objA);
                d dVar2 = new d(MediaLibrary.e.EntityTypeContainer, d.b.ID_TYPE_PID, j10);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    throw new IllegalStateException(this.f74157a.concat(" : changeCollaborationInviteType: MediaLibrary is null").toString());
                }
                m<p472x6.a> mVarV = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).V(dVar2, z10);
                dVar.f74119a = this;
                dVar.f74122d = 1;
                objA = P0.a(mVarV, dVar);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = dVar.f74119a;
                r.b(objA);
            }
            kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
            p472x6.a aVar2 = (p472x6.a) objA;
            SVMediaError sVMediaError = aVar2.f83000a;
            if (sVMediaError.code() != null && sVMediaError.code() != SVMediaError.a.NoError) {
                String str2 = this.f74157a;
                SVMediaError.a aVarCode = sVMediaError.code();
                sVMediaError.code().getClass();
                Objects.toString(aVarCode);
                int i12 = aVar2.f83005f;
                if (i12 == 0) {
                    return new e(new Error((String) null, new Integer(sVMediaError.code().a()), "CHANGE_INVITE_COLLABORATION_ERROR", (String) null, sVMediaError.code().name(), (ErrorMeta) null, 41, (C5263g) null));
                }
                if (i12 != 1) {
                    str = i12 != 2 ? "UNKNOWN_ERROR" : "COLLABORATION_MAX_PENDING_REQUEST";
                } else {
                    str = "COLLABORATION_MAX_ACTIVE_COLLABORATORS";
                }
                return new e(new Error((String) null, (Integer) 0, str, (String) null, "", (ErrorMeta) null, 41, (C5263g) null));
            }
            return new e(null);
        } catch (Exception e10) {
            String str3 = this.f74157a;
            e10.getMessage();
            return new e(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, e10.getMessage(), (ErrorMeta) null, 43, (C5263g) null));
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
    public final java.lang.Object d(long r29, p150gi.c r31) {
        /*
            Method dump skipped, instruction units count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p339q9.l.d(long, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object e(long j10, c cVar) {
        f fVar;
        l lVar = this;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i10 = fVar.f74136d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f74136d = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(lVar, cVar);
            }
        } else {
            fVar = new f(lVar, cVar);
        }
        Object objA = fVar.f74134b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = fVar.f74136d;
        try {
            if (i11 == 0) {
                r.b(objA);
                d dVar = new d(MediaLibrary.e.EntityTypeContainer, d.b.ID_TYPE_PID, j10);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    throw new IllegalStateException(lVar.f74157a.concat(" : endCollaboration: MediaLibrary is null").toString());
                }
                m<p472x6.a> mVarB0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).b0(dVar);
                fVar.f74133a = lVar;
                fVar.f74136d = 1;
                objA = P0.a(mVarB0, fVar);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lVar = fVar.f74133a;
                r.b(objA);
            }
            kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
            p472x6.a aVar2 = (p472x6.a) objA;
            SVMediaError sVMediaError = aVar2.f83000a;
            if (sVMediaError.code() != null && sVMediaError.code() != SVMediaError.a.NoError) {
                String str = lVar.f74157a;
                SVMediaError.a aVarCode = sVMediaError.code();
                sVMediaError.code().getClass();
                Objects.toString(aVarCode);
                int iA = sVMediaError.code().a();
                return new p359r9.d(new Error((String) null, new Integer(iA), "END_COLLABORATION_ERROR", (String) null, sVMediaError.code().name(), (ErrorMeta) null, 41, (C5263g) null), null, 2);
            }
            return new p359r9.d(null, new Long(aVar2.f83003d), 1);
        } catch (Exception e10) {
            return new p359r9.d(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, e10.getMessage(), (ErrorMeta) null, 43, (C5263g) null), null, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object g(String str, String str2, c cVar) {
        g gVar;
        String str3;
        l lVar = this;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f74140d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f74140d = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(lVar, cVar);
            }
        } else {
            gVar = new g(lVar, cVar);
        }
        Object objA = gVar.f74138b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = gVar.f74140d;
        try {
            if (i11 == 0) {
                r.b(objA);
                if (str.length() == 0) {
                    throw new IllegalArgumentException("playlist global id is empty");
                }
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    throw new IllegalStateException(lVar.f74157a.concat(" : joinCollaboration: MediaLibrary is null").toString());
                }
                m<p472x6.a> mVarG0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).g0(str, str2);
                gVar.f74137a = lVar;
                gVar.f74140d = 1;
                objA = P0.a(mVarG0, gVar);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lVar = gVar.f74137a;
                r.b(objA);
            }
            kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
            p472x6.a aVar2 = (p472x6.a) objA;
            SVMediaError sVMediaError = aVar2.f83000a;
            if (sVMediaError.code() != null && sVMediaError.code() != SVMediaError.a.NoError) {
                String str4 = lVar.f74157a;
                SVMediaError.a aVarCode = sVMediaError.code();
                sVMediaError.code().getClass();
                Objects.toString(aVarCode);
                int i12 = aVar2.f83005f;
                if (i12 == 0) {
                    return new f(new Error((String) null, new Integer(sVMediaError.code().a()), "JOIN_COLLABORATION_ERROR_CLOSED_INVITE_LINK", (String) null, sVMediaError.code().name(), (ErrorMeta) null, 41, (C5263g) null), null, null, 6);
                }
                if (i12 != 1) {
                    str3 = i12 != 2 ? "UNKNOWN_ERROR" : "COLLABORATION_MAX_PENDING_REQUEST";
                } else {
                    str3 = "COLLABORATION_MAX_ACTIVE_COLLABORATORS";
                }
                return new f(new Error((String) null, (Integer) 0, str3, (String) null, "", (ErrorMeta) null, 41, (C5263g) null), null, null, 6);
            }
            return new f(null, aVar2.f83004e, new Long(aVar2.f83003d), 1);
        } catch (Exception e10) {
            String str5 = lVar.f74157a;
            e10.getMessage();
            return new f(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, e10.getMessage(), (ErrorMeta) null, 43, (C5263g) null), null, null, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object h(long j10, c cVar) {
        h hVar;
        if (cVar instanceof h) {
            hVar = (h) cVar;
            int i10 = hVar.f74144d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f74144d = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, cVar);
            }
        } else {
            hVar = new h(this, cVar);
        }
        Object objA = hVar.f74142b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = hVar.f74144d;
        try {
            if (i11 == 0) {
                r.b(objA);
                d dVar = new d(MediaLibrary.e.EntityTypeContainer, d.b.ID_TYPE_PID, j10);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    throw new IllegalStateException(this.f74157a.concat(" : leaveCollaboration: MediaLibrary is null").toString());
                }
                m<p472x6.a> mVarI0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).i0(dVar);
                hVar.f74141a = this;
                hVar.f74144d = 1;
                objA = P0.a(mVarI0, hVar);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = hVar.f74141a;
                r.b(objA);
            }
            kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
            SVMediaError sVMediaError = ((p472x6.a) objA).f83000a;
            if (sVMediaError.code() != null && sVMediaError.code() != SVMediaError.a.NoError) {
                String str = this.f74157a;
                SVMediaError.a aVarCode = sVMediaError.code();
                sVMediaError.code().getClass();
                Objects.toString(aVarCode);
                int iA = sVMediaError.code().a();
                return new g(new Error((String) null, new Integer(iA), "LEAVE_COLLABORATION_ERROR", (String) null, sVMediaError.code().name(), (ErrorMeta) null, 41, (C5263g) null));
            }
            return new g(null);
        } catch (Exception e10) {
            return new g(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, e10.getMessage(), (ErrorMeta) null, 43, (C5263g) null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object i(long j10, c cVar, String str) {
        i iVar;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i10 = iVar.f74148d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f74148d = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, cVar);
            }
        } else {
            iVar = new i(this, cVar);
        }
        Object objA = iVar.f74146b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = iVar.f74148d;
        try {
            if (i11 == 0) {
                r.b(objA);
                if (str.length() == 0) {
                    throw new IllegalArgumentException("social profile id is empty");
                }
                d dVar = new d(MediaLibrary.e.EntityTypeContainer, d.b.ID_TYPE_PID, j10);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    throw new IllegalStateException(this.f74157a.concat(" : removeCollaboration: MediaLibrary is null").toString());
                }
                m<p472x6.a> mVarN0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).n0(dVar, str);
                iVar.f74145a = this;
                iVar.f74148d = 1;
                objA = P0.a(mVarN0, iVar);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = iVar.f74145a;
                r.b(objA);
            }
            kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
            SVMediaError sVMediaError = ((p472x6.a) objA).f83000a;
            if (sVMediaError.code() != null && sVMediaError.code() != SVMediaError.a.NoError) {
                String str2 = this.f74157a;
                SVMediaError.a aVarCode = sVMediaError.code();
                sVMediaError.code().getClass();
                Objects.toString(aVarCode);
                int iA = sVMediaError.code().a();
                return new h(new Error((String) null, new Integer(iA), "REMOVE_COLLABORATION_ERROR", (String) null, sVMediaError.code().name(), (ErrorMeta) null, 41, (C5263g) null));
            }
            return new h(null);
        } catch (Exception e10) {
            return new h(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, e10.getMessage(), (ErrorMeta) null, 43, (C5263g) null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object j(long j10, c cVar) {
        j jVar;
        l lVar = this;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i10 = jVar.f74152d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f74152d = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(lVar, cVar);
            }
        } else {
            jVar = new j(lVar, cVar);
        }
        Object objA = jVar.f74150b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = jVar.f74152d;
        try {
            if (i11 == 0) {
                r.b(objA);
                d dVar = new d(MediaLibrary.e.EntityTypeContainer, d.b.ID_TYPE_PID, j10);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    throw new IllegalStateException(lVar.f74157a.concat(" : resetPlaylistCollaborationInviteUrl: MediaLibrary is null").toString());
                }
                m<p472x6.a> mVarP0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).p0(dVar);
                jVar.f74149a = lVar;
                jVar.f74152d = 1;
                objA = P0.a(mVarP0, jVar);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lVar = jVar.f74149a;
                r.b(objA);
            }
            kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
            p472x6.a aVar2 = (p472x6.a) objA;
            SVMediaError sVMediaError = aVar2.f83000a;
            if (sVMediaError.code() != null && sVMediaError.code() != SVMediaError.a.NoError) {
                String str = lVar.f74157a;
                SVMediaError.a aVarCode = sVMediaError.code();
                sVMediaError.code().getClass();
                Objects.toString(aVarCode);
                int iA = sVMediaError.code().a();
                return new i(new Error((String) null, new Integer(iA), "RESET_INVITE_LINK_COLLABORATION_ERROR", (String) null, sVMediaError.code().name(), (ErrorMeta) null, 41, (C5263g) null), null, null, 6);
            }
            return new i(null, aVar2.f83001b, new Long(aVar2.f83002c), 1);
        } catch (Exception e10) {
            return new i(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, e10.getMessage(), (ErrorMeta) null, 43, (C5263g) null), null, null, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object k(long j10, boolean z10, c cVar) {
        k kVar;
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i10 = kVar.f74156d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f74156d = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, cVar);
            }
        } else {
            kVar = new k(this, cVar);
        }
        Object objA = kVar.f74154b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = kVar.f74156d;
        try {
            if (i11 == 0) {
                r.b(objA);
                d dVar = new d(MediaLibrary.e.EntityTypeContainer, d.b.ID_TYPE_PID, j10);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    throw new IllegalStateException(this.f74157a.concat(" : startCollaboration: MediaLibrary is null").toString());
                }
                m<p472x6.a> mVarT0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).t0(dVar, z10);
                kVar.f74153a = this;
                kVar.f74156d = 1;
                objA = P0.a(mVarT0, kVar);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = kVar.f74153a;
                r.b(objA);
            }
            kotlin.jvm.internal.l.f(objA, "toSuspendable(...)");
            p472x6.a aVar2 = (p472x6.a) objA;
            SVMediaError sVMediaError = aVar2.f83000a;
            if (sVMediaError.code() != null && sVMediaError.code() != SVMediaError.a.NoError) {
                String str = this.f74157a;
                SVMediaError.a aVarCode = sVMediaError.code();
                sVMediaError.code().getClass();
                Objects.toString(aVarCode);
                int iA = sVMediaError.code().a();
                return new j(new Error((String) null, new Integer(iA), "START_COLLABORATION_ERROR", (String) null, sVMediaError.code().name(), (ErrorMeta) null, 41, (C5263g) null), null, null, null, 30);
            }
            return new j(null, aVar2.f83001b, new Long(aVar2.f83002c), new Long(aVar2.f83003d), 1);
        } catch (Throwable th2) {
            String str2 = this.f74157a;
            th2.getMessage();
            return new j(new Error((String) null, (Integer) null, "MEDIA_LIBRARY_ERROR", (String) null, th2.getMessage(), (ErrorMeta) null, 43, (C5263g) null), null, null, null, 30);
        }
    }
}
