package com.apple.android.music.typeadapter;

import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.model.Link;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.firebase.messaging.Constants;
import ek.d;
import gk.B;
import gk.C5006d;
import gk.k;
import gk.l;
import gk.m;
import gk.p;
import gk.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import p044bk.c;
import p088dk.e;
import p088dk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ!\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010+\u001a\u00020*8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/apple/android/music/typeadapter/FcStructureSerializer;", "Lbk/c;", "Lcom/apple/android/music/model/PageModule;", "<init>", "()V", "Lgk/k;", "jsonDecoder", "Lgk/l;", "element", "readModelObject", "(Lgk/k;Lgk/l;)Lcom/apple/android/music/model/PageModule;", "Lgk/d;", "parent", "", "readChildrenArray", "(Lgk/k;Lgk/d;Lcom/apple/android/music/model/PageModule;)V", "module", "readContentArray", "", "readContentId", "(Lgk/l;)Ljava/lang/String;", "readLinksArray", "", "readLink", "(Lgk/k;Lgk/l;)Ljava/lang/Object;", "Lek/d;", "encoder", "value", "serialize", "(Lek/d;Lcom/apple/android/music/model/PageModule;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/model/PageModule;", "", "fcKind", "", "isValidFcKind", "(I)Z", "Lcom/apple/android/music/typeadapter/ArtworkUrlSerializer;", "artworkSerializer", "Lcom/apple/android/music/typeadapter/ArtworkUrlSerializer;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class FcStructureSerializer implements c<PageModule> {
    private final ArtworkUrlSerializer artworkSerializer = ArtworkUrlSerializer.INSTANCE;
    private final e descriptor = h.b("FcStructure", new e[0]);

    private final void readChildrenArray(k jsonDecoder, C5006d element, PageModule parent) {
        if (element.f58903a.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<l> it = element.f58903a.iterator();
        while (it.hasNext()) {
            PageModule modelObject = readModelObject(jsonDecoder, it.next());
            if (modelObject != null) {
                arrayList.add(modelObject);
            }
        }
        arrayList.trimToSize();
        parent.setChildren(arrayList);
    }

    private final void readContentArray(k jsonDecoder, C5006d element, PageModule module) {
        if (element.f58903a.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<l> it = element.f58903a.iterator();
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

    private final String readContentId(l element) {
        if (!(element instanceof y)) {
            return null;
        }
        for (Map.Entry<String, l> entry : ((y) element).f58943a.entrySet()) {
            String key = entry.getKey();
            l value = entry.getValue();
            if ("contentId".equals(key) && (value instanceof B)) {
                B b10 = (B) value;
                if (b10.f()) {
                    return b10.d();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Object readLink(k jsonDecoder, l element) {
        if (element instanceof y) {
            String strD = null;
            String strD2 = null;
            String strD3 = null;
            String strD4 = null;
            String strD5 = null;
            for (Map.Entry<String, l> entry : ((y) element).f58943a.entrySet()) {
                String key = entry.getKey();
                l value = entry.getValue();
                if (value instanceof B) {
                    B b10 = (B) value;
                    if (b10.f()) {
                        switch (key.hashCode()) {
                            case -880905839:
                                if (key.equals(InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TARGET)) {
                                    strD5 = b10.d();
                                }
                                break;
                            case -407108748:
                                if (key.equals("contentId")) {
                                    strD3 = b10.d();
                                }
                                break;
                            case 116079:
                                if (key.equals("url")) {
                                    strD2 = b10.d();
                                }
                                break;
                            case 3575610:
                                if (key.equals("type")) {
                                    strD = b10.d();
                                }
                                break;
                            case 102727412:
                                if (key.equals(Constants.ScionAnalytics.PARAM_LABEL)) {
                                    strD4 = b10.d();
                                }
                                break;
                        }
                    }
                }
            }
            if (GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equals(strD)) {
                return strD3;
            }
            if (strD2 != null) {
                Link link = new Link();
                link.setLabel(strD4);
                link.setUrl(strD2);
                if (strD5 != null) {
                    link.setExternal("external".equals(strD5));
                }
                return link;
            }
        }
        return null;
    }

    private final void readLinksArray(k jsonDecoder, C5006d element, PageModule module) {
        if (element.f58903a.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<l> it = element.f58903a.iterator();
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
    private final PageModule readModelObject(k jsonDecoder, l element) {
        if (!(element instanceof y)) {
            return null;
        }
        PageModule pageModule = new PageModule();
        boolean z10 = true;
        for (Map.Entry<String, l> entry : ((y) element).f58943a.entrySet()) {
            String key = entry.getKey();
            l value = entry.getValue();
            if (z10) {
                switch (key.hashCode()) {
                    case -1422590710:
                        if (!key.equals("adamId")) {
                            continue;
                        } else if (value instanceof B) {
                            B b10 = (B) value;
                            if (b10.f()) {
                                pageModule.setId(b10.d());
                            }
                        }
                        break;
                    case -1281026575:
                        if (!key.equals("fcKind")) {
                            continue;
                        } else if (value instanceof B) {
                            B b11 = (B) value;
                            if (m.i(b11) != null) {
                                int iH = m.h(b11);
                                boolean zIsValidFcKind = isValidFcKind(iH);
                                pageModule.setKind(iH);
                                z10 = zIsValidFcKind;
                            }
                        }
                        break;
                    case -930131835:
                        if (!key.equals("designBadge")) {
                            continue;
                        } else if (value instanceof B) {
                            B b12 = (B) value;
                            if (b12.f()) {
                                pageModule.setBadge(b12.d());
                            }
                        }
                        break;
                    case -839930415:
                        if (!key.equals("separatorOverride")) {
                            continue;
                        } else if (value instanceof B) {
                            B b13 = (B) value;
                            if (b13.f()) {
                                pageModule.setSeparatorOverride(b13.d());
                            }
                        }
                        break;
                    case -731949068:
                        if (key.equals("artwork")) {
                            pageModule.setImageUrl((String) jsonDecoder.g().a(this.artworkSerializer, value));
                        } else {
                            continue;
                        }
                        break;
                    case -361151935:
                        if (!key.equals("seeAllUrl")) {
                            continue;
                        } else if (value instanceof B) {
                            B b14 = (B) value;
                            if (b14.f()) {
                                pageModule.setRoomUrl(b14.d());
                            }
                        }
                        break;
                    case -56677412:
                        if (!key.equals("Description")) {
                            continue;
                        } else if (value instanceof B) {
                            B b15 = (B) value;
                            if (b15.f()) {
                                pageModule.setDescription(b15.d());
                            }
                        }
                        break;
                    case 3321850:
                        if (key.equals(OfferKt.LINK_OFFER)) {
                            Object link = readLink(jsonDecoder, value);
                            if (link instanceof String) {
                                pageModule.setContentIds(new ArrayList(Bd.c.l(link)));
                            } else if (link instanceof Link) {
                                pageModule.setLinks(new ArrayList(Bd.c.l(link)));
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
                        } else if (value instanceof C5006d) {
                            readLinksArray(jsonDecoder, (C5006d) value, pageModule);
                        }
                        break;
                    case 110371416:
                        if (key.equals("title")) {
                        }
                        break;
                    case 951530617:
                        if (!key.equals(GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
                            continue;
                        } else if (value instanceof C5006d) {
                            readContentArray(jsonDecoder, (C5006d) value, pageModule);
                        }
                        break;
                    case 1604206095:
                        if (!key.equals("displayStyle")) {
                            continue;
                        } else if (value instanceof B) {
                            B b16 = (B) value;
                            if (b16.f()) {
                                pageModule.setViewDisplayType(b16.d());
                            }
                        }
                        break;
                    case 1659526655:
                        if (!key.equals("children")) {
                            continue;
                        } else if (value instanceof C5006d) {
                            readChildrenArray(jsonDecoder, (C5006d) value, pageModule);
                        }
                        break;
                    case 1661617404:
                        if (!key.equals("designTag")) {
                            continue;
                        } else if (value instanceof B) {
                            B b17 = (B) value;
                            if (b17.f()) {
                                pageModule.setTag(b17.d());
                            }
                        }
                        break;
                    default:
                        continue;
                }
                if (value instanceof B) {
                    B b18 = (B) value;
                    if (b18.f()) {
                        pageModule.setTitle(b18.d());
                    }
                }
            }
        }
        if (z10) {
            return pageModule;
        }
        return null;
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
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

    @Override // p044bk.b
    public PageModule deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        PageModule modelObject = null;
        k kVar = decoder instanceof k ? (k) decoder : null;
        if (kVar == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        l lVarA = kVar.A();
        if (!(lVarA instanceof y)) {
            return null;
        }
        for (Map.Entry<String, l> entry : ((y) lVarA).f58943a.entrySet()) {
            String key = entry.getKey();
            l value = entry.getValue();
            if ("model".equals(key)) {
                modelObject = readModelObject(kVar, value);
            }
        }
        return modelObject;
    }

    @Override // p044bk.j
    public void serialize(d encoder, PageModule value) {
        kotlin.jvm.internal.l.g(encoder, "encoder");
        p pVar = encoder instanceof p ? (p) encoder : null;
        if (pVar == null) {
            throw new IllegalStateException("This serializer can only be used with JSON");
        }
        pVar.E(new y(p042bi.y.f36259a));
    }
}
