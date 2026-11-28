package p903uj;

import com.apple.android.music.model.notifications.InappNotificationsDB;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1139e0;
import p106Ei.InterfaceC1143g0;
import p168Hi.AbstractC1986J;
import p659gj.C18789h;
import tj.C23360c;
import tj.InterfaceC23369l;

/* JADX INFO: renamed from: uj.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23583j extends AbstractC23567b {

    /* JADX INFO: renamed from: c */
    public final AbstractC1986J f78813c;

    /* JADX INFO: renamed from: d */
    public final List<InterfaceC1143g0> f78814d;

    /* JADX INFO: renamed from: e */
    public final Collection<AbstractC23607z> f78815e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23583j(AbstractC1986J abstractC1986J, List list, Collection collection, C23360c c23360c) {
        super((InterfaceC23369l) c23360c);
        if (list == null) {
            m29931o(1);
            throw null;
        }
        if (collection == null) {
            m29931o(2);
            throw null;
        }
        if (c23360c == null) {
            m29931o(3);
            throw null;
        }
        this.f78813c = abstractC1986J;
        this.f78814d = Collections.unmodifiableList(new ArrayList(list));
        this.f78815e = Collections.unmodifiableCollection(collection);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m29931o(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TEMPLATE_PARAMETERS;
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getParameters";
        } else if (i10 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i10 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i10 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: e */
    public final boolean mo1236e() {
        return true;
    }

    @Override // p903uj.AbstractC23575f
    /* JADX INFO: renamed from: g */
    public final Collection<AbstractC23607z> mo1237g() {
        Collection<AbstractC23607z> collection = this.f78815e;
        if (collection != null) {
            return collection;
        }
        m29931o(6);
        throw null;
    }

    @Override // p903uj.InterfaceC23563Y
    public final List<InterfaceC1143g0> getParameters() {
        List<InterfaceC1143g0> list = this.f78814d;
        if (list != null) {
            return list;
        }
        m29931o(4);
        throw null;
    }

    @Override // p903uj.AbstractC23575f
    /* JADX INFO: renamed from: k */
    public final InterfaceC1139e0 mo1238k() {
        return InterfaceC1139e0.a.f3444a;
    }

    @Override // p903uj.AbstractC23567b
    /* JADX INFO: renamed from: p */
    public final InterfaceC1138e mo1235d() {
        AbstractC1986J abstractC1986J = this.f78813c;
        if (abstractC1986J != null) {
            return abstractC1986J;
        }
        m29931o(5);
        throw null;
    }

    public final String toString() {
        return C18789h.m24931g(this.f78813c).f58409a;
    }
}
