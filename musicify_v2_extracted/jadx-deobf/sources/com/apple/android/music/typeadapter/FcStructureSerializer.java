package com.apple.android.music.typeadapter;

import bi.C10086y;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.model.Link;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.firebase.messaging.Constants;
import dk.C18180h;
import dk.InterfaceC18177e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18817l;
import p660gk.C18809d;
import p660gk.C18818m;
import p660gk.C18830y;
import p660gk.InterfaceC18816k;
import p660gk.InterfaceC18821p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ!\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010+\u001a\u00020*8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, m26487d2 = {"Lcom/apple/android/music/typeadapter/FcStructureSerializer;", "Lbk/c;", "Lcom/apple/android/music/model/PageModule;", "<init>", "()V", "Lgk/k;", "jsonDecoder", "Lgk/l;", "element", "readModelObject", "(Lgk/k;Lgk/l;)Lcom/apple/android/music/model/PageModule;", "Lgk/d;", "parent", "", "readChildrenArray", "(Lgk/k;Lgk/d;Lcom/apple/android/music/model/PageModule;)V", "module", "readContentArray", "", "readContentId", "(Lgk/l;)Ljava/lang/String;", "readLinksArray", "", "readLink", "(Lgk/k;Lgk/l;)Ljava/lang/Object;", "Lek/d;", "encoder", "value", "serialize", "(Lek/d;Lcom/apple/android/music/model/PageModule;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/model/PageModule;", "", "fcKind", "", "isValidFcKind", "(I)Z", "Lcom/apple/android/music/typeadapter/ArtworkUrlSerializer;", "artworkSerializer", "Lcom/apple/android/music/typeadapter/ArtworkUrlSerializer;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class FcStructureSerializer implements InterfaceC10091c<PageModule> {
    private final ArtworkUrlSerializer artworkSerializer = ArtworkUrlSerializer.INSTANCE;
    private final InterfaceC18177e descriptor = C18180h.m24205b("FcStructure", new InterfaceC18177e[0]);

    private final void readChildrenArray(InterfaceC18816k jsonDecoder, C18809d element, PageModule parent) {
        if (element.f60463a.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC18817l> it = element.f60463a.iterator();
        while (it.hasNext()) {
            PageModule modelObject = readModelObject(jsonDecoder, it.next());
            if (modelObject != null) {
                arrayList.add(modelObject);
            }
        }
        arrayList.trimToSize();
        parent.setChildren(arrayList);
    }

    private final void readContentArray(InterfaceC18816k jsonDecoder, C18809d element, PageModule module) {
        if (element.f60463a.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC18817l> it = element.f60463a.iterator();
        while (it.hasNext()) {
            String contentId = readContentId(it.next());
            if (contentId != null) {
                arrayList.add(contentId);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.trimToSize();
        module.setContentIds(arrayList);
    }

    private final String readContentId(AbstractC18817l element) {
        if (!(element instanceof C18830y)) {
            return null;
        }
        for (Map.Entry<String, AbstractC18817l> entry : ((C18830y) element).f60503a.entrySet()) {
            String key = entry.getKey();
            AbstractC18817l value = entry.getValue();
            if ("contentId".equals(key) && (value instanceof AbstractC18803B)) {
                AbstractC18803B abstractC18803B = (AbstractC18803B) value;
                if (abstractC18803B.mo25049f()) {
                    return abstractC18803B.mo25048d();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Object readLink(InterfaceC18816k jsonDecoder, AbstractC18817l element) {
        if (element instanceof C18830y) {
            String strMo25048d = null;
            String strMo25048d2 = null;
            String strMo25048d3 = null;
            String strMo25048d4 = null;
            String strMo25048d5 = null;
            for (Map.Entry<String, AbstractC18817l> entry : ((C18830y) element).f60503a.entrySet()) {
                String key = entry.getKey();
                AbstractC18817l value = entry.getValue();
                if (value instanceof AbstractC18803B) {
                    AbstractC18803B abstractC18803B = (AbstractC18803B) value;
                    if (abstractC18803B.mo25049f()) {
                        switch (key.hashCode()) {
                            case -880905839:
                                if (key.equals(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TARGET)) {
                                    strMo25048d5 = abstractC18803B.mo25048d();
                                }
                                break;
                            case -407108748:
                                if (key.equals("contentId")) {
                                    strMo25048d3 = abstractC18803B.mo25048d();
                                }
                                break;
                            case 116079:
                                if (key.equals("url")) {
                                    strMo25048d2 = abstractC18803B.mo25048d();
                                }
                                break;
                            case 3575610:
                                if (key.equals("type")) {
                                    strMo25048d = abstractC18803B.mo25048d();
                                }
                                break;
                            case 102727412:
                                if (key.equals(Constants.ScionAnalytics.PARAM_LABEL)) {
                                    strMo25048d4 = abstractC18803B.mo25048d();
                                }
                                break;
                        }
                    }
                }
            }
            if (GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equals(strMo25048d)) {
                return strMo25048d3;
            }
            if (strMo25048d2 != null) {
                Link link = new Link();
                link.setLabel(strMo25048d4);
                link.setUrl(strMo25048d2);
                if (strMo25048d5 != null) {
                    link.setExternal("external".equals(strMo25048d5));
                }
                return link;
            }
        }
        return null;
    }

    private final void readLinksArray(InterfaceC18816k jsonDecoder, C18809d element, PageModule module) {
        if (element.f60463a.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<AbstractC18817l> it = element.f60463a.iterator();
        while (it.hasNext()) {
            Object link = readLink(jsonDecoder, it.next());
            if (link instanceof String) {
                arrayList2.add(link);
            } else if (link instanceof Link) {
                arrayList.add(link);
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.trimToSize();
            module.setLinks(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList2.trimToSize();
        module.setContentIds(arrayList2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final PageModule readModelObject(InterfaceC18816k jsonDecoder, AbstractC18817l element) {
        if (!(element instanceof C18830y)) {
            return null;
        }
        PageModule pageModule = new PageModule();
        boolean z10 = true;
        for (Map.Entry<String, AbstractC18817l> entry : ((C18830y) element).f60503a.entrySet()) {
            String key = entry.getKey();
            AbstractC18817l value = entry.getValue();
            if (z10) {
                switch (key.hashCode()) {
                    case -1422590710:
                        if (!key.equals("adamId")) {
                            continue;
                        } else if (value instanceof AbstractC18803B) {
                            AbstractC18803B abstractC18803B = (AbstractC18803B) value;
                            if (abstractC18803B.mo25049f()) {
                                pageModule.setId(abstractC18803B.mo25048d());
                            }
                        }
                        break;
                    case -1281026575:
                        if (!key.equals("fcKind")) {
                            continue;
                        } else if (value instanceof AbstractC18803B) {
                            AbstractC18803B abstractC18803B2 = (AbstractC18803B) value;
                            if (C18818m.m25067i(abstractC18803B2) != null) {
                                int iM25066h = C18818m.m25066h(abstractC18803B2);
                                boolean zIsValidFcKind = isValidFcKind(iM25066h);
                                pageModule.setKind(iM25066h);
                                z10 = zIsValidFcKind;
                            }
                        }
                        break;
                    case -930131835:
                        if (!key.equals("designBadge")) {
                            continue;
                        } else if (value instanceof AbstractC18803B) {
                            AbstractC18803B abstractC18803B3 = (AbstractC18803B) value;
                            if (abstractC18803B3.mo25049f()) {
                                pageModule.setBadge(abstractC18803B3.mo25048d());
                            }
                        }
                        break;
                    case -839930415:
                        if (!key.equals("separatorOverride")) {
                            continue;
                        } else if (value instanceof AbstractC18803B) {
                            AbstractC18803B abstractC18803B4 = (AbstractC18803B) value;
                            if (abstractC18803B4.mo25049f()) {
                                pageModule.setSeparatorOverride(abstractC18803B4.mo25048d());
                            }
                        }
                        break;
                    case -731949068:
                        if (key.equals("artwork")) {
                            pageModule.setImageUrl((String) jsonDecoder.mo25058g().m25050a(this.artworkSerializer, value));
                        } else {
                            continue;
                        }
                        break;
                    case -361151935:
                        if (!key.equals("seeAllUrl")) {
                            continue;
                        } else if (value instanceof AbstractC18803B) {
                            AbstractC18803B abstractC18803B5 = (AbstractC18803B) value;
                            if (abstractC18803B5.mo25049f()) {
                                pageModule.setRoomUrl(abstractC18803B5.mo25048d());
                            }
                        }
                        break;
                    case -56677412:
                        if (!key.equals("Description")) {
                            continue;
                        } else if (value instanceof AbstractC18803B) {
                            AbstractC18803B abstractC18803B6 = (AbstractC18803B) value;
                            if (abstractC18803B6.mo25049f()) {
                                pageModule.setDescription(abstractC18803B6.mo25048d());
                            }
                        }
                        break;
                    case 3321850:
                        if (key.equals(OfferKt.LINK_OFFER)) {
                            Object link = readLink(jsonDecoder, value);
                            if (link instanceof String) {
                                pageModule.setContentIds(new ArrayList(C0354c.m568l(link)));
                            } else if (link instanceof Link) {
                                pageModule.setLinks(new ArrayList(C0354c.m568l(link)));
                            }
                        } else {
                            continue;
                        }
                        break;
                    case 3373707:
                        if (key.equals("name")) {
                        }
                        break;
                    case 102977465:
                        if (!key.equals("links")) {
                            continue;
                        } else if (value instanceof C18809d) {
                            readLinksArray(jsonDecoder, (C18809d) value, pageModule);
                        }
                        break;
                    case 110371416:
                        if (key.equals("title")) {
                        }
                        break;
                    case 951530617:
                        if (!key.equals(GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
                            continue;
                        } else if (value instanceof C18809d) {
                            readContentArray(jsonDecoder, (C18809d) value, pageModule);
                        }
                        break;
                    case 1604206095:
                        if (!key.equals("displayStyle")) {
                            continue;
                        } else if (value instanceof AbstractC18803B) {
                            AbstractC18803B abstractC18803B7 = (AbstractC18803B) value;
                            if (abstractC18803B7.mo25049f()) {
                                pageModule.setViewDisplayType(abstractC18803B7.mo25048d());
                            }
                        }
                        break;
                    case 1659526655:
                        if (!key.equals("children")) {
                            continue;
                        } else if (value instanceof C18809d) {
                            readChildrenArray(jsonDecoder, (C18809d) value, pageModule);
                        }
                        break;
                    case 1661617404:
                        if (!key.equals("designTag")) {
                            continue;
                        } else if (value instanceof AbstractC18803B) {
                            AbstractC18803B abstractC18803B8 = (AbstractC18803B) value;
                            if (abstractC18803B8.mo25049f()) {
                                pageModule.setTag(abstractC18803B8.mo25048d());
                            }
                        }
                        break;
                    default:
                        continue;
                }
                if (value instanceof AbstractC18803B) {
                    AbstractC18803B abstractC18803B9 = (AbstractC18803B) value;
                    if (abstractC18803B9.mo25049f()) {
                        pageModule.setTitle(abstractC18803B9.mo25048d());
                    }
                }
            }
        }
        if (z10) {
            return pageModule;
        }
        return null;
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return this.descriptor;
    }

    public boolean isValidFcKind(int fcKind) {
        if (fcKind == 83 || fcKind == 330 || fcKind == 332 || fcKind == 345 || fcKind == 367 || fcKind == 391 || fcKind == 394 || fcKind == 407 || fcKind == 410 || fcKind == 382 || fcKind == 383 || fcKind == 401 || fcKind == 402 || fcKind == 404 || fcKind == 405) {
            return true;
        }
        switch (fcKind) {
            case 315:
            case 316:
            case 317:
                return true;
            default:
                switch (fcKind) {
                    case 320:
                    case 321:
                    case 322:
                    case 323:
                        return true;
                    default:
                        switch (fcKind) {
                            case 326:
                            case 327:
                            case 328:
                                return true;
                            default:
                                switch (fcKind) {
                                    case 336:
                                    case 337:
                                    case 338:
                                    case 339:
                                        return true;
                                    default:
                                        switch (fcKind) {
                                            case 353:
                                            case 354:
                                            case 355:
                                            case 356:
                                                return true;
                                            default:
                                                switch (fcKind) {
                                                    case 385:
                                                    case 386:
                                                    case 387:
                                                    case 388:
                                                    case 389:
                                                        return true;
                                                    default:
                                                        return false;
                                                }
                                        }
                                }
                        }
                }
        }
    }

    @Override // p569bk.InterfaceC10090b
    public PageModule deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        PageModule modelObject = null;
        InterfaceC18816k interfaceC18816k = decoder instanceof InterfaceC18816k ? (InterfaceC18816k) decoder : null;
        if (interfaceC18816k == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        AbstractC18817l abstractC18817lMo25057A = interfaceC18816k.mo25057A();
        if (!(abstractC18817lMo25057A instanceof C18830y)) {
            return null;
        }
        for (Map.Entry<String, AbstractC18817l> entry : ((C18830y) abstractC18817lMo25057A).f60503a.entrySet()) {
            String key = entry.getKey();
            AbstractC18817l value = entry.getValue();
            if ("model".equals(key)) {
                modelObject = readModelObject(interfaceC18816k, value);
            }
        }
        return modelObject;
    }

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, PageModule value) {
        C19981l.m26525g(encoder, "encoder");
        InterfaceC18821p interfaceC18821p = encoder instanceof InterfaceC18821p ? (InterfaceC18821p) encoder : null;
        if (interfaceC18821p == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        interfaceC18821p.mo25075E(new C18830y(C10086y.f36820a));
    }
}
