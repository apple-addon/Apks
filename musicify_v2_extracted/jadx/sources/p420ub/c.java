package p420ub;

import D1.v;
import Gj.A;
import Gj.w;
import android.net.Uri;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.Criteria;
import com.apple.android.music.storeapi.modelprivate.FpdiConfig;
import com.apple.android.music.storeapi.modelprivate.FpdiSignParams;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.SignedAction;
import com.google.gson.Gson;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p243lb.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76514a = c.class.getSimpleName();

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.storeapi.operations.decorators.FpdiRequestDecorator", f = "FpdiRequestDecorator.kt", l = {138, BR.hasOwnerRequestedToFollow, BR.hasPrevious}, m = "apply")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f76515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Request f76516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f76517c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f76519e;

        public a(p150gi.c cVar) {
            super(cVar);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f76517c = obj;
            this.f76519e |= Integer.MIN_VALUE;
            return c.this.a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:147:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a2 A[PHI: r16
      0x00a2: PHI (r16v3 java.lang.String) = 
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v1 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v2 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
      (r16v0 java.lang.String)
     binds: [B:83:0x018c, B:94:0x01c9, B:75:0x0166, B:78:0x0174, B:79:0x0176, B:62:0x013b, B:64:0x0141, B:67:0x0149, B:69:0x014f, B:71:0x0153, B:35:0x00b2, B:55:0x0125, B:30:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0100  */
    /* JADX WARN: Code duplicated, block: B:50:0x010c  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r18v6 java.lang.Object, still in use, count: 2, list:
          (r18v6 java.lang.Object) from 0x00fc: PHI (r18 I:??) = (r18v3 java.lang.Object), (r18v6 java.lang.Object) binds: [B:46:0x00fa, B:149:0x00fc] A[DONT_GENERATE, DONT_INLINE]
          (r18v6 java.lang.Object) from 0x00e7: CHECK_CAST (kotlin.Pair) (r18v6 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // p420ub.f
    public final java.lang.Object a(com.apple.android.music.storeapi.modelprivate.Request r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
            Method dump skipped, instruction units count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p420ub.c.a(com.apple.android.music.storeapi.modelprivate.Request, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:103:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:118:0x0210 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0210 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:67:0x0129  */
    /* JADX WARN: Code duplicated, block: B:69:0x012f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:87:0x0185  */
    /* JADX WARN: Code duplicated, block: B:89:0x018b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0190  */
    /* JADX WARN: Code duplicated, block: B:92:0x0193  */
    /* JADX WARN: Code duplicated, block: B:99:0x01cd  */
    /* JADX WARN: Instruction removed from duplicated block: B:101:0x01ef, please report this as an issue */
    public final Object c(Request request, p150gi.c cVar) throws Exception {
        d dVar;
        Criteria criteria;
        Criteria criteria2;
        Criteria criteria3;
        Criteria criteria4;
        Map<String, String[]> action;
        String[] strArr;
        int i10;
        String path;
        String path2;
        String urlRegex;
        String host;
        Uri uri;
        String host2;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i11 = dVar.f76524e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                dVar.f76524e = i11 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object objB = dVar.f76522c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = dVar.f76524e;
        if (i12 == 0) {
            r.b(objB);
            b bVarE = v.e();
            dVar.f76520a = this;
            dVar.f76521b = request;
            dVar.f76524e = 1;
            objB = b.b(bVarE, null, dVar, 3);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            request = dVar.f76521b;
            this = dVar.f76520a;
            r.b(objB);
        }
        Map map = (Map) ((Bag) objB).valueFromPath((Object) null, "fpdi-config");
        if (map != null) {
            FpdiConfig fpdiConfig = (FpdiConfig) new Gson().fromJson(new Gson().toJson(map), FpdiConfig.class);
            SignedAction[] signedActions = fpdiConfig.getSignedActions();
            if (signedActions == null || signedActions.length == 0) {
                String str = this.f76514a;
                map.toString();
                return null;
            }
            for (SignedAction signedAction : fpdiConfig.getSignedActions()) {
                String str2 = this.f76514a;
                Criteria criteria5 = signedAction.getCriteria();
                String host3 = criteria5 != null ? criteria5.getHost() : null;
                if (host3 != null && host3.length() != 0) {
                    criteria = signedAction.getCriteria();
                    if (criteria != null) {
                        criteria2 = signedAction.getCriteria();
                        if (criteria2 != null) {
                            criteria3 = signedAction.getCriteria();
                            if (criteria3 != null) {
                                criteria4 = signedAction.getCriteria();
                                if (criteria4 != null) {
                                    action = criteria4.getAction();
                                } else {
                                    action = null;
                                }
                                if (action == null) {
                                }
                                Uri uri2 = request.getUri();
                                signedAction.toString();
                                Objects.toString(uri2);
                                return new FpdiSignParams(signedAction, fpdiConfig);
                            }
                            criteria4 = signedAction.getCriteria();
                            if (criteria4 != null) {
                                action = criteria4.getAction();
                            } else {
                                action = null;
                            }
                            if (action == null) {
                            }
                            Uri uri3 = request.getUri();
                            signedAction.toString();
                            Objects.toString(uri3);
                            return new FpdiSignParams(signedAction, fpdiConfig);
                        }
                        criteria3 = signedAction.getCriteria();
                        if (criteria3 != null) {
                            criteria4 = signedAction.getCriteria();
                            if (criteria4 != null) {
                                action = criteria4.getAction();
                            } else {
                                action = null;
                            }
                            if (action == null) {
                            }
                            Uri uri4 = request.getUri();
                            signedAction.toString();
                            Objects.toString(uri4);
                            return new FpdiSignParams(signedAction, fpdiConfig);
                        }
                        criteria4 = signedAction.getCriteria();
                        if (criteria4 != null) {
                            action = criteria4.getAction();
                        } else {
                            action = null;
                        }
                        if (action == null) {
                        }
                        Uri uri5 = request.getUri();
                        signedAction.toString();
                        Objects.toString(uri5);
                        return new FpdiSignParams(signedAction, fpdiConfig);
                    }
                    criteria2 = signedAction.getCriteria();
                    if (criteria2 != null) {
                        criteria3 = signedAction.getCriteria();
                        if (criteria3 != null) {
                            criteria4 = signedAction.getCriteria();
                            if (criteria4 != null) {
                                action = criteria4.getAction();
                            } else {
                                action = null;
                            }
                            if (action == null) {
                            }
                            Uri uri6 = request.getUri();
                            signedAction.toString();
                            Objects.toString(uri6);
                            return new FpdiSignParams(signedAction, fpdiConfig);
                        }
                        criteria4 = signedAction.getCriteria();
                        if (criteria4 != null) {
                            action = criteria4.getAction();
                        } else {
                            action = null;
                        }
                        if (action == null) {
                        }
                        Uri uri7 = request.getUri();
                        signedAction.toString();
                        Objects.toString(uri7);
                        return new FpdiSignParams(signedAction, fpdiConfig);
                    }
                    criteria3 = signedAction.getCriteria();
                    if (criteria3 != null) {
                        criteria4 = signedAction.getCriteria();
                        if (criteria4 != null) {
                            action = criteria4.getAction();
                        } else {
                            action = null;
                        }
                        if (action == null) {
                        }
                        Uri uri8 = request.getUri();
                        signedAction.toString();
                        Objects.toString(uri8);
                        return new FpdiSignParams(signedAction, fpdiConfig);
                    }
                    criteria4 = signedAction.getCriteria();
                    if (criteria4 != null) {
                        action = criteria4.getAction();
                    } else {
                        action = null;
                    }
                    if (action == null) {
                    }
                    Uri uri9 = request.getUri();
                    signedAction.toString();
                    Objects.toString(uri9);
                    return new FpdiSignParams(signedAction, fpdiConfig);
                }
                Criteria criteria6 = signedAction.getCriteria();
                String urlRegex2 = criteria6 != null ? criteria6.getUrlRegex() : null;
                if ((urlRegex2 == null || urlRegex2.length() == 0) && signedAction.getActions() == null) {
                    signedAction.toString();
                } else {
                    criteria = signedAction.getCriteria();
                    if (criteria != null || (host = criteria.getHost()) == null || host.length() <= 0 || (uri = request.getUri()) == null || (host2 = uri.getHost()) == null || !w.x(host2, signedAction.getCriteria().getHost(), false)) {
                        criteria2 = signedAction.getCriteria();
                        if (criteria2 != null || (urlRegex = criteria2.getUrlRegex()) == null || urlRegex.length() <= 0 || request.getUri() == null) {
                            criteria3 = signedAction.getCriteria();
                            if (criteria3 != null || (path2 = criteria3.getPath()) == null || path2.length() <= 0 || request.getUri() == null) {
                                criteria4 = signedAction.getCriteria();
                                if (criteria4 != null) {
                                    action = criteria4.getAction();
                                } else {
                                    action = null;
                                }
                                if (action == null && request.getUri() != null) {
                                    Uri uri10 = request.getUri();
                                    l.d(uri10);
                                    String path3 = uri10.getPath();
                                    if (path3 != null) {
                                        if (w.E(path3, "/" + p042bi.v.c0(signedAction.getCriteria().getAction().keySet()), false)) {
                                            strArr = signedAction.getCriteria().getAction().get(p042bi.v.c0(signedAction.getCriteria().getAction().keySet()));
                                            if (strArr != null) {
                                                for (String str3 : strArr) {
                                                    Uri uri11 = request.getUri();
                                                    l.d(uri11);
                                                    path = uri11.getPath();
                                                    if (path != null || !A.F(path, str3, false)) {
                                                    }
                                                }
                                            }
                                        }
                                        signedAction.toString();
                                    } else {
                                        strArr = signedAction.getCriteria().getAction().get(p042bi.v.c0(signedAction.getCriteria().getAction().keySet()));
                                        if (strArr != null) {
                                            while (i10 < r8) {
                                                Uri uri12 = request.getUri();
                                                l.d(uri12);
                                                path = uri12.getPath();
                                                if (path != null) {
                                                }
                                            }
                                            signedAction.toString();
                                        }
                                    }
                                }
                                Uri uri13 = request.getUri();
                                signedAction.toString();
                                Objects.toString(uri13);
                                return new FpdiSignParams(signedAction, fpdiConfig);
                            }
                            Uri uri14 = request.getUri();
                            l.d(uri14);
                            List<String> pathSegments = uri14.getPathSegments();
                            l.f(pathSegments, "getPathSegments(...)");
                            List<String> list = pathSegments;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator<T> it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (l.c((String) it.next(), signedAction.getCriteria().getPath())) {
                                            criteria4 = signedAction.getCriteria();
                                            if (criteria4 != null) {
                                                action = criteria4.getAction();
                                            } else {
                                                action = null;
                                            }
                                            if (action == null) {
                                            }
                                            Uri uri15 = request.getUri();
                                            signedAction.toString();
                                            Objects.toString(uri15);
                                            return new FpdiSignParams(signedAction, fpdiConfig);
                                        }
                                    }
                                }
                            }
                            signedAction.toString();
                        } else {
                            String pattern = signedAction.getCriteria().getUrlRegex();
                            l.g(pattern, "pattern");
                            Pattern patternCompile = Pattern.compile(pattern);
                            l.f(patternCompile, "compile(...)");
                            if (patternCompile.matcher(String.valueOf(request.getUri())).matches()) {
                                criteria3 = signedAction.getCriteria();
                                if (criteria3 != null) {
                                    criteria4 = signedAction.getCriteria();
                                    if (criteria4 != null) {
                                        action = criteria4.getAction();
                                    } else {
                                        action = null;
                                    }
                                    if (action == null) {
                                    }
                                    Uri uri16 = request.getUri();
                                    signedAction.toString();
                                    Objects.toString(uri16);
                                    return new FpdiSignParams(signedAction, fpdiConfig);
                                }
                                criteria4 = signedAction.getCriteria();
                                if (criteria4 != null) {
                                    action = criteria4.getAction();
                                } else {
                                    action = null;
                                }
                                if (action == null) {
                                }
                                Uri uri17 = request.getUri();
                                signedAction.toString();
                                Objects.toString(uri17);
                                return new FpdiSignParams(signedAction, fpdiConfig);
                            }
                            signedAction.toString();
                        }
                    } else {
                        signedAction.toString();
                    }
                }
            }
        }
        return null;
    }

    @Override // p420ub.f
    public final void b(Request request) {
    }
}
