package p139G9;

import ai.C8537n;
import ai.C8541r;
import bi.C10075n;
import bi.C10076o;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import ci.C10360c;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.anthem.AddOperation;
import com.apple.android.music.mediaapi.models.anthem.AnthemResponse;
import com.apple.android.music.mediaapi.models.anthem.AnthemTrack;
import com.apple.android.music.mediaapi.models.anthem.Edit;
import com.apple.android.music.mediaapi.models.anthem.Idea;
import com.apple.android.music.mediaapi.models.anthem.Link;
import com.apple.android.music.mediaapi.models.anthem.MoveOperation;
import com.apple.android.music.mediaapi.models.anthem.Operation;
import com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation;
import com.apple.android.music.mediaapi.models.anthem.RemoveOperation;
import com.apple.android.music.mediaapi.models.anthem.Results;
import com.apple.android.music.mediaapi.models.anthem.Revision;
import com.apple.android.music.mediaapi.models.anthem.Safety;
import com.apple.android.music.mediaapi.models.anthem.UpdateOperation;
import com.apple.android.music.mediaapi.repository.MediaApiPage;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15515P0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p053C9.C0584G;
import p1000zh.AbstractC25927m;
import p116F7.C1322e;
import p149Gj.C1731v;
import p219K6.EnumC3240a;
import p222K9.C3250g;
import p222K9.EnumC3244a;
import p259M6.C3651d;
import p280N6.C3918f;
import p280N6.InterfaceC3919g;
import p603dc.C18088c;
import p793o8.AbstractC21129a;
import p793o8.AbstractC21134f;
import p793o8.C21136h;

/* JADX INFO: renamed from: G9.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1612g {

    /* JADX INFO: renamed from: a */
    public final String f5196a = C1612g.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f5197b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final ArrayList f5198c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final C1624s f5199d = new C1624s();

    /* JADX INFO: renamed from: G9.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5200a;

        static {
            int[] iArr = new int[EnumC3244a.values().length];
            try {
                iArr[EnumC3244a.QUERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3244a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3244a.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3244a.REORDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC3244a.TITLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC3244a.INIT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f5200a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C1611f m2701b(AnthemResponse anthemResponse) {
        Results results;
        Safety safety;
        String label;
        Link link;
        String url;
        Link link2;
        if (anthemResponse == null || (results = anthemResponse.getResults()) == null || (safety = results.getSafety()) == null) {
            return null;
        }
        String text = safety.getText();
        String str = "";
        if (text == null) {
            text = "";
        }
        ArrayList<Link> links = safety.getLinks();
        if (links == null || (link2 = (Link) C10083v.m14449e0(0, links)) == null || (label = link2.getLabel()) == null) {
            label = "";
        }
        ArrayList<Link> links2 = safety.getLinks();
        if (links2 != null && (link = (Link) C10083v.m14449e0(0, links2)) != null && (url = link.getUrl()) != null) {
            str = url;
        }
        return new C1611f(text, label, str);
    }

    /* JADX INFO: renamed from: c */
    public static C1607b m2702c(EnumC3244a enumC3244a, AnthemResponse anthemResponse) {
        EnumC3240a enumC3240a;
        Error error;
        if (anthemResponse == null) {
            return new C1607b(EnumC3240a.ANTHEM_NETWORK, "Timeout");
        }
        switch (a.f5200a[enumC3244a.ordinal()]) {
            case 1:
                enumC3240a = EnumC3240a.ANTHEM_QUERY;
                break;
            case 2:
                enumC3240a = EnumC3240a.ANTHEM_QUICK_ACTION_ADD;
                break;
            case 3:
                enumC3240a = EnumC3240a.ANTHEM_QUICK_ACTION_REFRESH;
                break;
            case 4:
                enumC3240a = EnumC3240a.ANTHEM_QUICK_ACTION_REORDER;
                break;
            case 5:
                enumC3240a = EnumC3240a.ANTHEM_QUICK_ACTION_TITLE;
                break;
            case 6:
                enumC3240a = EnumC3240a.ANTHEM_INIT;
                break;
            default:
                throw new C8537n();
        }
        Error[] errors = anthemResponse.getErrors();
        if (errors == null || (error = (Error) C10075n.m14363W(0, errors)) == null) {
            return null;
        }
        error.toString();
        C18088c.m24076c(new Exception("ErrorType:" + enumC3240a + " , action = " + enumC3244a + " ,  Message=" + error));
        return new C1607b(enumC3240a, error.toString());
    }

    /* JADX WARN: Code duplicated, block: B:77:0x016a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:83:0x007c A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final Object m2703a(AnthemResponse anthemResponse, AbstractC18775c abstractC18775c) throws Exception {
        C1613h c1613h;
        Results results;
        Edit edit;
        Revision revision;
        Object obj;
        Object fVar;
        Object cVar;
        if (abstractC18775c instanceof C1613h) {
            c1613h = (C1613h) abstractC18775c;
            int i10 = c1613h.f5205e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1613h.f5205e = i10 - Integer.MIN_VALUE;
            } else {
                c1613h = new C1613h(this, abstractC18775c);
            }
        } else {
            c1613h = new C1613h(this, abstractC18775c);
        }
        Object objM2709i = c1613h.f5203c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1613h.f5205e;
        if (i11 == 0) {
            C8541r.m11034b(objM2709i);
            if (anthemResponse == null || (results = anthemResponse.getResults()) == null || (edit = results.getEdit()) == null || (revision = edit.getRevision()) == null) {
                return null;
            }
            c1613h.f5201a = this;
            c1613h.f5202b = revision;
            c1613h.f5205e = 1;
            objM2709i = m2709i(revision, c1613h);
            if (objM2709i == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Revision revision2 = c1613h.f5202b;
            C1612g c1612g = c1613h.f5201a;
            C8541r.m11034b(objM2709i);
            revision = revision2;
            this = c1612g;
        }
        Map map = (Map) objM2709i;
        this.getClass();
        revision.getId();
        revision.getOperations().size();
        C1322e c1322e = new C1322e(this, map);
        ArrayList<Operation> operations = revision.getOperations();
        ArrayList arrayList = new ArrayList();
        for (Operation anthemOp : operations) {
            if (anthemOp instanceof AddOperation) {
                Object objInvoke = c1322e.invoke(anthemOp);
                if (objInvoke == null) {
                    fVar = null;
                } else {
                    obj = objInvoke;
                }
                if (fVar != null) {
                    arrayList.add(fVar);
                }
            } else {
                obj = null;
            }
            C19981l.m26525g(anthemOp, "anthemOp");
            if (!(anthemOp instanceof AddOperation)) {
                if (anthemOp instanceof RemoveOperation) {
                    cVar = new AbstractC21129a.d(14, (Object) null, ((RemoveOperation) anthemOp).getItemUUID(), (String) null);
                } else if (anthemOp instanceof MoveOperation) {
                    MoveOperation moveOperation = (MoveOperation) anthemOp;
                    cVar = new AbstractC21129a.c(moveOperation.getItemUUID(), moveOperation.getPositionUUID(), C1609d.m2698a(moveOperation.getPositionType(), moveOperation.getInsertUUID()), null, null);
                } else if (anthemOp instanceof RemoveAllOperation) {
                    List<String> idsList = ((RemoveAllOperation) anthemOp).getIdsList();
                    ArrayList arrayList2 = new ArrayList(C10077p.m14397A(idsList, 10));
                    Iterator<T> it = idsList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new AbstractC21129a.d(14, (Object) null, (String) it.next(), (String) null));
                    }
                    fVar = new AbstractC21129a.e(arrayList2);
                } else {
                    if (!(anthemOp instanceof UpdateOperation)) {
                        throw new C8537n();
                    }
                    C10360c c10360c = new C10360c();
                    String name = ((UpdateOperation) anthemOp).getName();
                    if (name != null) {
                        c10360c.put("playlist_name_key", name);
                    }
                    fVar = new AbstractC21129a.f(c10360c.m14842b());
                }
                fVar = cVar;
            } else {
                if (obj == null) {
                    throw new IllegalArgumentException("value must be provided for AddOperation");
                }
                AddOperation addOperation = (AddOperation) anthemOp;
                String itemUUID = addOperation.getItemUUID();
                if (itemUUID == null) {
                    throw new IllegalStateException("AddOperation.itemUUID must not be null");
                }
                String positionUUID = addOperation.getPositionUUID();
                if (positionUUID == null) {
                    throw new IllegalStateException("AddOperation.positionUUID must not be null");
                }
                fVar = new AbstractC21129a.a(itemUUID, positionUUID, obj, C1609d.m2698a(addOperation.getPositionType(), addOperation.getInsertUUID()), null);
            }
            if (fVar != null) {
                arrayList.add(fVar);
            }
        }
        String id2 = revision.getId();
        C21136h c21136h = new C21136h(id2, arrayList);
        this.f5197b.put(id2, c21136h);
        return new C1610e(c21136h, map);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Serializable m2704d(AbstractC18775c abstractC18775c) {
        C1614i c1614i;
        ArrayList<Idea> playlistIdeas;
        if (abstractC18775c instanceof C1614i) {
            c1614i = (C1614i) abstractC18775c;
            int i10 = c1614i.f5208c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1614i.f5208c = i10 - Integer.MIN_VALUE;
            } else {
                c1614i = new C1614i(this, abstractC18775c);
            }
        } else {
            c1614i = new C1614i(this, abstractC18775c);
        }
        Object objM2712b = c1614i.f5206a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1614i.f5208c;
        if (i11 == 0) {
            C8541r.m11034b(objM2712b);
            c1614i.f5208c = 1;
            objM2712b = this.f5199d.m2712b(c1614i);
            if (objM2712b == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM2712b);
        }
        AnthemResponse anthemResponse = (AnthemResponse) objM2712b;
        if (anthemResponse == null || (playlistIdeas = anthemResponse.getPlaylistIdeas()) == null) {
            return C10085x.f36819a;
        }
        ArrayList arrayList = new ArrayList(C10077p.m14397A(playlistIdeas, 10));
        for (Idea idea : playlistIdeas) {
            arrayList.add(new C1608c(idea.getDisplayText(), idea.getQueryText()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: e */
    public final Object m2705e(String str, String str2, String str3, List list, AbstractC18775c abstractC18775c) {
        C1615j c1615j;
        ArrayList arrayList;
        Results results;
        Edit edit;
        String rationale;
        C1612g c1612g = this;
        if (abstractC18775c instanceof C1615j) {
            c1615j = (C1615j) abstractC18775c;
            int i10 = c1615j.f5212d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1615j.f5212d = i10 - Integer.MIN_VALUE;
            } else {
                c1615j = new C1615j(c1612g, abstractC18775c);
            }
        } else {
            c1615j = new C1615j(c1612g, abstractC18775c);
        }
        C1615j c1615j2 = c1615j;
        Object objM2713c = c1615j2.f5210b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1615j2.f5212d;
        if (i11 == 0) {
            C8541r.m11034b(objM2713c);
            if (list != null) {
                List<C3250g> list2 = list;
                arrayList = new ArrayList(C10077p.m14397A(list2, 10));
                for (C3250g playlistEditItem : list2) {
                    C19981l.m26525g(playlistEditItem, "playlistEditItem");
                    String id2 = playlistEditItem.f10843e.getId();
                    if (id2 == null) {
                        id2 = "";
                    }
                    arrayList.add(new AnthemTrack(id2, (String) null, playlistEditItem.f10839a, playlistEditItem.f10840b, 2, (C19976g) null));
                }
            } else {
                arrayList = null;
            }
            ArrayList arrayList2 = arrayList;
            c1615j2.f5209a = c1612g;
            c1615j2.f5212d = 1;
            objM2713c = c1612g.f5199d.m2713c(str, str2, str3, arrayList2, c1615j2);
            if (objM2713c == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1612g = c1615j2.f5209a;
            C8541r.m11034b(objM2713c);
        }
        AnthemResponse anthemResponse = (AnthemResponse) objM2713c;
        if (anthemResponse != null && (results = anthemResponse.getResults()) != null && (edit = results.getEdit()) != null && (rationale = edit.getRationale()) != null) {
            c1612g.f5198c.add(rationale);
        }
        EnumC3244a enumC3244a = EnumC3244a.INIT;
        c1612g.getClass();
        return new C1606a(m2702c(enumC3244a, anthemResponse), m2701b(anthemResponse), 4);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0113  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v21, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: f */
    public final Object m2706f(EnumC3244a enumC3244a, String str, String str2, String str3, String str4, String str5, List list, String str6, List list2, AbstractC18775c abstractC18775c) throws Exception {
        C1616k c1616k;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i10;
        Object obj;
        EnumC3244a enumC3244a2;
        char c10;
        Object updateOperation;
        ?? M14391u;
        AddOperation addOperationM2699b;
        EnumC3244a enumC3244a3;
        AnthemResponse anthemResponse;
        C1607b c1607b;
        C1612g c1612g;
        C1611f c1611f;
        Results results;
        Edit edit;
        String rationale;
        C1610e c1610e;
        EnumC3240a enumC3240a;
        C1612g c1612g2 = this;
        if (abstractC18775c instanceof C1616k) {
            c1616k = (C1616k) abstractC18775c;
            int i11 = c1616k.f5220h;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1616k.f5220h = i11 - Integer.MIN_VALUE;
            } else {
                c1616k = new C1616k(c1612g2, abstractC18775c);
            }
        } else {
            c1616k = new C1616k(c1612g2, abstractC18775c);
        }
        C1616k c1616k2 = c1616k;
        Object objM2703a = c1616k2.f5218f;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c1616k2.f5220h;
        if (i12 != 0) {
            if (i12 == 1) {
                EnumC3244a enumC3244a4 = c1616k2.f5214b;
                C1612g c1612g3 = c1616k2.f5213a;
                C8541r.m11034b(objM2703a);
                enumC3244a2 = enumC3244a4;
                c1612g2 = c1612g3;
                obj = objM2703a;
                i10 = 2;
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1611f = c1616k2.f5217e;
                c1607b = c1616k2.f5216d;
                anthemResponse = c1616k2.f5215c;
                enumC3244a3 = c1616k2.f5214b;
                c1612g = c1616k2.f5213a;
                C8541r.m11034b(objM2703a);
            }
            c1610e = (C1610e) objM2703a;
            if (c1607b == null || c1611f != null || c1610e != null) {
                return new C1606a(c1607b, c1611f, c1610e);
            }
            c1612g.getClass();
            Results results2 = anthemResponse != null ? anthemResponse.getResults() : null;
            Objects.toString(enumC3244a3);
            Objects.toString(results2);
            switch (a.f5200a[enumC3244a3.ordinal()]) {
                case 1:
                    enumC3240a = EnumC3240a.ANTHEM_QUERY;
                    break;
                case 2:
                    enumC3240a = EnumC3240a.ANTHEM_QUICK_ACTION_ADD;
                    break;
                case 3:
                    enumC3240a = EnumC3240a.ANTHEM_QUICK_ACTION_REFRESH;
                    break;
                case 4:
                    enumC3240a = EnumC3240a.ANTHEM_QUICK_ACTION_REORDER;
                    break;
                case 5:
                    enumC3240a = EnumC3240a.ANTHEM_QUICK_ACTION_TITLE;
                    break;
                case 6:
                    enumC3240a = EnumC3240a.ANTHEM_INIT;
                    break;
                default:
                    throw new C8537n();
            }
            return new C1606a(new C1607b(enumC3240a, ""), (C1611f) null, 6);
        }
        C8541r.m11034b(objM2703a);
        c1616k2.f5213a = c1612g2;
        c1616k2.f5214b = enumC3244a;
        c1616k2.f5220h = 1;
        char c11 = '\n';
        if (list != null) {
            List<C3250g> list3 = list;
            ArrayList arrayList3 = new ArrayList(C10077p.m14397A(list3, 10));
            for (C3250g playlistEditItem : list3) {
                C19981l.m26525g(playlistEditItem, "playlistEditItem");
                String id2 = playlistEditItem.f10843e.getId();
                arrayList3.add(new AnthemTrack(id2 == null ? "" : id2, (String) null, playlistEditItem.f10839a, playlistEditItem.f10840b, 2, (C19976g) null));
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        if (list2 != null) {
            ArrayList arrayList4 = new ArrayList();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                C21136h crdtRevision = (C21136h) it.next();
                C19981l.m26525g(crdtRevision, "crdtRevision");
                Iterable<AbstractC21129a> iterable = crdtRevision.f68768b;
                ArrayList arrayList5 = new ArrayList();
                for (AbstractC21129a op : iterable) {
                    if (op instanceof AbstractC21129a.b) {
                        AbstractC21129a.b op2 = (AbstractC21129a.b) op;
                        C19981l.m26525g(op2, "op");
                        Iterable<AbstractC21129a.d> iterable2 = op2.f68737a;
                        M14391u = new ArrayList();
                        for (AbstractC21129a.d dVar : iterable2) {
                            String str7 = dVar.f68745c;
                            if (str7 == null) {
                                addOperationM2699b = null;
                            } else {
                                Object obj2 = dVar.f68744b;
                                if (((C3250g) obj2) == null) {
                                    addOperationM2699b = null;
                                } else {
                                    String str8 = dVar.f68746d;
                                    addOperationM2699b = C1609d.m2699b(new AbstractC21129a.a(dVar.f68743a, str7, obj2, str8 != null ? new AbstractC21134f.a(str8) : AbstractC21134f.c.f68760a, null));
                                }
                            }
                            if (addOperationM2699b != null) {
                                M14391u.add(addOperationM2699b);
                            }
                            c11 = '\n';
                        }
                        c10 = c11;
                    } else {
                        C19981l.m26525g(op, "op");
                        if (op instanceof AbstractC21129a.a) {
                            updateOperation = C1609d.m2699b((AbstractC21129a.a) op);
                        } else if (op instanceof AbstractC21129a.d) {
                            updateOperation = new RemoveOperation(((AbstractC21129a.d) op).f68743a, null, 0, 6, null);
                        } else {
                            if (op instanceof AbstractC21129a.c) {
                                AbstractC21129a.c cVar = (AbstractC21129a.c) op;
                                Pair pairM2700c = C1609d.m2700c(cVar.f68740c);
                                updateOperation = new MoveOperation(cVar.f68738a, cVar.f68739b, ((Number) pairM2700c.component1()).intValue(), (String) pairM2700c.component2());
                            } else if (op instanceof AbstractC21129a.e) {
                                Iterable iterable3 = ((AbstractC21129a.e) op).f68747a;
                                c10 = '\n';
                                ArrayList arrayList6 = new ArrayList(C10077p.m14397A(iterable3, 10));
                                Iterator it2 = iterable3.iterator();
                                while (it2.hasNext()) {
                                    arrayList6.add(((AbstractC21129a.d) it2.next()).f68743a);
                                }
                                updateOperation = new RemoveAllOperation(arrayList6);
                            } else {
                                c10 = '\n';
                                if (!(op instanceof AbstractC21129a.f)) {
                                    throw new IllegalArgumentException("Unsupported Operation");
                                }
                                String str9 = (String) ((AbstractC21129a.f) op).f68748a.get("playlist_name_key");
                                updateOperation = str9 == null ? null : new UpdateOperation(str9, null, null, null, null, null, null, null, C13449BR.isShowOffYourPlaylistMode, null);
                            }
                            M14391u = C10076o.m14391u(updateOperation);
                        }
                        c10 = '\n';
                        M14391u = C10076o.m14391u(updateOperation);
                    }
                    C10080s.m14400D((Iterable) M14391u, arrayList5);
                    c11 = c10;
                }
                char c12 = c11;
                ArrayList arrayList7 = new ArrayList(arrayList5);
                Revision revision = arrayList7.isEmpty() ? null : new Revision(crdtRevision.f68767a, arrayList7, null, null, null, null, null, false, false, 508, null);
                if (revision != null) {
                    arrayList4.add(revision);
                }
                c11 = c12;
            }
            arrayList2 = arrayList4;
        } else {
            arrayList2 = null;
        }
        i10 = 2;
        Object objM2714e = c1612g2.f5199d.m2714e(str3, enumC3244a, str4, str5, arrayList, str, str2, arrayList2, str6, c1616k2);
        if (objM2714e != enumC18475a) {
            obj = objM2714e;
            enumC3244a2 = enumC3244a;
        }
        return enumC18475a;
        AnthemResponse anthemResponse2 = (AnthemResponse) obj;
        if (anthemResponse2 != null && (results = anthemResponse2.getResults()) != null && (edit = results.getEdit()) != null && (rationale = edit.getRationale()) != null) {
            c1612g2.f5198c.add(rationale);
        }
        c1612g2.getClass();
        C1607b c1607bM2702c = m2702c(enumC3244a2, anthemResponse2);
        C1611f c1611fM2701b = m2701b(anthemResponse2);
        c1616k2.f5213a = c1612g2;
        c1616k2.f5214b = enumC3244a2;
        c1616k2.f5215c = anthemResponse2;
        c1616k2.f5216d = c1607bM2702c;
        c1616k2.f5217e = c1611fM2701b;
        c1616k2.f5220h = i10;
        objM2703a = c1612g2.m2703a(anthemResponse2, c1616k2);
        if (objM2703a != enumC18475a) {
            enumC3244a3 = enumC3244a2;
            anthemResponse = anthemResponse2;
            c1607b = c1607bM2702c;
            c1612g = c1612g2;
            c1611f = c1611fM2701b;
            c1610e = (C1610e) objM2703a;
            if (c1607b == null) {
            }
            return new C1606a(c1607b, c1611f, c1610e);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Serializable m2707g(ArrayList arrayList, ArrayList arrayList2, AbstractC18775c abstractC18775c) throws Exception {
        C1617l c1617l;
        List list;
        if (abstractC18775c instanceof C1617l) {
            c1617l = (C1617l) abstractC18775c;
            int i10 = c1617l.f5225e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1617l.f5225e = i10 - Integer.MIN_VALUE;
            } else {
                c1617l = new C1617l(this, abstractC18775c);
            }
        } else {
            c1617l = new C1617l(this, abstractC18775c);
        }
        Object objM19376a = c1617l.f5223c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1617l.f5225e;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            ArrayList arrayList3 = new ArrayList();
            C3918f.a aVar = new C3918f.a();
            aVar.f13347f = false;
            aVar.m5995b(InterfaceC3919g.c.MediaTypeSong);
            aVar.m5995b(InterfaceC3919g.c.MediaTypeMusicVideo);
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Long lM2968r = C1731v.m2968r((String) it.next());
                    if (lM2968r != null) {
                        arrayList3.add(new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, C3651d.b.ID_TYPE_STORE_ID, lM2968r.longValue()));
                    }
                }
            }
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Long lM2968r2 = C1731v.m2968r((String) it2.next());
                    if (lM2968r2 != null) {
                        arrayList3.add(new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, C3651d.b.ID_TYPE_SAGA_ID, lM2968r2.longValue()));
                    }
                }
            }
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 == null) {
                throw new IllegalStateException(this.f5196a.concat(" : queryIds: MediaLibrary is null").toString());
            }
            AbstractC25927m<AbstractC10525l> abstractC25927mM15128j0 = ((C10503a) mediaLibraryM15114d0).m15128j0(arrayList3, new C3918f(aVar));
            c1617l.f5221a = this;
            c1617l.f5222b = arrayList;
            c1617l.f5225e = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mM15128j0, c1617l);
            list = arrayList;
            if (objM19376a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list2 = c1617l.f5222b;
            this = c1617l.f5221a;
            C8541r.m11034b(objM19376a);
            list = list2;
        }
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        AbstractC10525l abstractC10525l = (AbstractC10525l) objM19376a;
        String str = this.f5196a;
        abstractC10525l.getItemCount();
        if (list != null) {
            new Integer(list.size());
        }
        abstractC10525l.m15164j();
        return abstractC10525l;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Serializable m2708h(ArrayList arrayList, ArrayList arrayList2, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Exception {
        C1618m c1618m;
        HashSet hashSet;
        Object objM2707g;
        Map map;
        List list;
        List list2;
        MediaEntity[] data;
        if (abstractC18775c instanceof C1618m) {
            c1618m = (C1618m) abstractC18775c;
            int i10 = c1618m.f5233h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1618m.f5233h = i10 - Integer.MIN_VALUE;
            } else {
                c1618m = new C1618m(this, abstractC18775c);
            }
        } else {
            c1618m = new C1618m(this, abstractC18775c);
        }
        Object obj = c1618m.f5231f;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1618m.f5233h;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            hashSet = new HashSet();
            c1618m.f5226a = this;
            c1618m.f5227b = arrayList;
            c1618m.f5228c = arrayList2;
            c1618m.f5229d = linkedHashMap;
            c1618m.f5230e = hashSet;
            c1618m.f5233h = 1;
            objM2707g = m2707g(arrayList, arrayList2, c1618m);
            list2 = arrayList;
            list = arrayList2;
            map = linkedHashMap;
            if (objM2707g == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            HashSet hashSet2 = c1618m.f5230e;
            Map map2 = c1618m.f5229d;
            List list3 = c1618m.f5228c;
            List list4 = c1618m.f5227b;
            C1612g c1612g = c1618m.f5226a;
            C8541r.m11034b(obj);
            hashSet = hashSet2;
            this = c1612g;
            objM2707g = obj;
            list2 = list4;
            list = list3;
            map = map2;
        }
        AbstractC10525l abstractC10525l = (AbstractC10525l) objM2707g;
        String str = this.f5196a;
        list2.size();
        list.size();
        abstractC10525l.getItemCount();
        if (abstractC10525l.getItemCount() > 0) {
            MediaApiResponse mediaApiResponseM1157o = C0584G.m1157o(abstractC10525l, true, new MediaApiPage(0, abstractC10525l.getItemCount()));
            if (mediaApiResponseM1157o != null && (data = mediaApiResponseM1157o.getData()) != null) {
                for (MediaEntity mediaEntity : data) {
                    String id2 = mediaEntity.getId();
                    if (id2 != null) {
                        map.put(id2, mediaEntity);
                        hashSet.add(id2);
                    }
                }
            }
        }
        return hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX INFO: renamed from: i */
    public final Object m2709i(Revision revision, AbstractC18775c abstractC18775c) throws Exception {
        C1619n c1619n;
        ArrayList<AddOperation> arrayList;
        LinkedHashMap linkedHashMap;
        List list;
        ?? r10;
        List list2;
        C1612g c1612g;
        Revision revision2;
        Map map;
        List list3;
        if (abstractC18775c instanceof C1619n) {
            c1619n = (C1619n) abstractC18775c;
            int i10 = c1619n.f5242j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1619n.f5242j = i10 - Integer.MIN_VALUE;
            } else {
                c1619n = new C1619n(this, abstractC18775c);
            }
        } else {
            c1619n = new C1619n(this, abstractC18775c);
        }
        Object objM2711a = c1619n.f5240g;
        Serializable serializable = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1619n.f5242j;
        if (i11 != 0) {
            if (i11 == 1) {
                LinkedHashMap linkedHashMap2 = c1619n.f5239f;
                ArrayList arrayList2 = c1619n.f5238e;
                List list4 = (List) c1619n.f5237d;
                list = c1619n.f5236c;
                Revision revision3 = c1619n.f5235b;
                C1612g c1612g2 = c1619n.f5234a;
                C8541r.m11034b(objM2711a);
                linkedHashMap = linkedHashMap2;
                r10 = c1612g2;
                arrayList = arrayList2;
                revision = revision3;
                list2 = list4;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = (Map) c1619n.f5237d;
                list3 = c1619n.f5236c;
                revision2 = c1619n.f5235b;
                C1612g c1612g3 = c1619n.f5234a;
                C8541r.m11034b(objM2711a);
                c1612g = c1612g3;
            }
            map.putAll((Map) objM2711a);
            String str = c1612g.f5196a;
            revision2.getId();
            list3.size();
            map.size();
            return map;
        }
        C8541r.m11034b(objM2711a);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList<Operation> operations = revision.getOperations();
        arrayList = new ArrayList();
        for (Object obj : operations) {
            if (obj instanceof AddOperation) {
                arrayList.add(obj);
            }
        }
        for (AddOperation addOperation : arrayList) {
            String catalogId = addOperation.getCatalogId();
            if (catalogId != null) {
                arrayList3.add(catalogId);
            }
            String cloudID = addOperation.getCloudID();
            if (cloudID != null) {
                arrayList4.add(cloudID);
            }
        }
        revision.getId();
        arrayList.size();
        linkedHashMap = new LinkedHashMap();
        c1619n.f5234a = this;
        c1619n.f5235b = revision;
        c1619n.f5236c = arrayList3;
        c1619n.f5237d = arrayList4;
        c1619n.f5238e = arrayList;
        c1619n.f5239f = linkedHashMap;
        c1619n.f5242j = 1;
        Serializable serializableM2708h = m2708h(arrayList3, arrayList4, linkedHashMap, c1619n);
        if (serializableM2708h != serializable) {
            list = arrayList3;
            objM2711a = serializableM2708h;
            list2 = arrayList4;
            this = this;
        }
        return serializable;
        Set set = (Set) objM2711a;
        Set set2 = set;
        List listM14462r0 = C10083v.m14462r0(list, set2);
        List listM14462r1 = C10083v.m14462r0(list2, set2);
        String str2 = r10.f5196a;
        revision.getId();
        arrayList.size();
        set.size();
        linkedHashMap.size();
        listM14462r0.toString();
        listM14462r1.toString();
        if (listM14462r0.isEmpty()) {
            return linkedHashMap;
        }
        c1619n.f5234a = r10;
        c1619n.f5235b = revision;
        c1619n.f5236c = arrayList;
        c1619n.f5237d = linkedHashMap;
        c1619n.f5238e = null;
        c1619n.f5239f = null;
        c1619n.f5242j = 2;
        objM2711a = r10.f5199d.m2711a(listM14462r0, c1619n);
        if (objM2711a != serializable) {
            c1612g = r10;
            revision2 = revision;
            map = linkedHashMap;
            list3 = arrayList;
            map.putAll((Map) objM2711a);
            String str3 = c1612g.f5196a;
            revision2.getId();
            list3.size();
            map.size();
            return map;
        }
        return serializable;
    }
}
